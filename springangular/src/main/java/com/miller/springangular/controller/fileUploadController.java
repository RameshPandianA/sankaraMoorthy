package com.miller.springangular.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import java.util.Base64;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import org.apache.pdfbox.pdmodel.PDDocument;

import java.io.InputStream;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/upload")
public class fileUploadController {

    @Value("${github.repo.owner}")
    private String repoOwner;

    @Value("${github.repo.name}")
    private String repoName;

    @Value("${github.token}")
    private String githubToken;

    @PostMapping("/gitHub")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {
        System.out.println("fileUploadController:uploadFile:Start");

        if (file.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please select a file to upload.");
        }

        try {

            // ✅ Step 1: Count pages in the PDF
            int pageCount = 0;
            try (InputStream inputStream = file.getInputStream(); PDDocument document = PDDocument.load(inputStream)) {
                pageCount = document.getNumberOfPages();
                System.out.println("PDF Page Count: " + pageCount);
            }

            // Generate a unique 8-digit random number and append it to the filename
            String randomSuffix = generateRandomSuffix();
            String originalFileName = file.getOriginalFilename();
            String uniqueFileName = addRandomSuffixToFileName(originalFileName, randomSuffix);

            // Encode file in Base64 (GitHub API requires base64)
            String base64Content = Base64.getEncoder().encodeToString(file.getBytes());

            // Build GitHub API URL
            String filePath = "uploads/" + uniqueFileName;
            String githubApiUrl = "https://api.github.com/repos/" + repoOwner + "/" + repoName + "/contents/"
                    + filePath;
            System.out.println("fileUploadController:uploadFile:filePath" + filePath);

            // Request body
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("message", "Uploaded " + uniqueFileName + " at " + Instant.now());
            requestBody.put("content", base64Content);

            // Set headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(githubToken);
            headers.set("Accept", "application/vnd.github+json");

            HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

            // Make HTTP PUT request
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<Map> response = restTemplate.exchange(githubApiUrl, HttpMethod.PUT, requestEntity,
                    Map.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                System.out.println("fileUploadController:uploadFile:Success:Start");
                Map<String, Object> responseBody = response.getBody();
                Map<String, Object> content = (Map<String, Object>) responseBody.get("content");
                String fileUrl = (String) content.get("html_url");
                return ResponseEntity.ok().body(new UploadResponse(fileUrl, pageCount));
            } else {
                System.out.println("fileUploadController:uploadFile:Failure:Start");
                return ResponseEntity.status(response.getStatusCode()).body("GitHub upload failed.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("fileUploadController:uploadFile:Exception" + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error uploading to GitHub: " + e.getMessage());
        }
    }

    // Utility method to generate a random 8-digit number
    private String generateRandomSuffix() {
        Random random = new Random();
        int randomNumber = 10000000 + random.nextInt(90000000); // Ensure 8-digit random number
        return String.valueOf(randomNumber);
    }

    // Utility method to append random number to the original filename
    private String addRandomSuffixToFileName(String originalFileName, String randomSuffix) {
        int dotIndex = originalFileName.lastIndexOf('.');
        if (dotIndex == -1) {
            return originalFileName + "_" + randomSuffix; // No extension, just append the random number
        }
        String nameWithoutExtension = originalFileName.substring(0, dotIndex);
        String extension = originalFileName.substring(dotIndex);
        return nameWithoutExtension + "_" + randomSuffix + extension;
    }

    // Response body to return after successful upload
    static class UploadResponse {
        private String fileUrl;
        private int pageCount;

        public UploadResponse(String fileUrl, int pageCount) {
            this.fileUrl = fileUrl;
            this.pageCount = pageCount;
        }

        public String getFileUrl() {
            return fileUrl;
        }

        public void setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
        }

        public int getPageCount() {
            return pageCount;
        }

        public void setPageCount(int pageCount) {
            this.pageCount = pageCount;
        }
    }
}
