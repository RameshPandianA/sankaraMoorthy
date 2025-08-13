package com.miller.springangular.controller;

import com.miller.springangular.model.appModel;
import com.miller.springangular.repository.appRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/print")
public class appController {

    @Autowired
    private appRepository userRepository;

    // 🔹 Save print request
    @PostMapping("/request")
    public appModel savePrintRequest(@RequestBody appModel user) {
        user.setStatus("Pending"); // default status
        return userRepository.save(user);
    }

    // 🔹 Get all print requests
    @GetMapping("/requests")
    public List<appModel> getAllRequests() {
        return userRepository.findAll();
    }

    // 🔹 Get request by ID
    @GetMapping("/request/{id}")
    public appModel getRequestById(@PathVariable Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // 🔹 Bulk update print requests
    @PostMapping("/bulkRequest")
    public List<appModel> bulkUpdateRequests(@RequestBody List<appModel> requests) {
        LocalDateTime currentDate = LocalDateTime.now(); // Get the current date and time
        for (appModel request : requests) {
            // You can update any other fields here if needed
            request.setStatus("Pending"); // example: setting status as "Processed"
            request.setDate(currentDate);
        }
        return userRepository.saveAll(requests); // Save all requests in the database
    }
}
