package com.miller.springangular.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "print_requests")
public class appModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_name")
    private String studentName;

    @Column(name = "file_name")
    private String fileName;

    @Column(name = "print_options")
    private String printOptions;

    @Column(name = "status")
    private String status;

    @Column(name = "contact")
    private String contact;

    @Column(name = "email")
    private String email;

    @Column(name = "numPages")
    private String numPages;

    @Column(name = "egPages")
    private String egPages;

    @Column(name = "numCopies")
    private int numCopies;

    @Column(name = "paperType")
    private String paperType;

    @Column(name = "color")
    private String color;

    @Column(name = "pageFormat")
    private String pageFormat;

    @Column(name = "date", columnDefinition = "TIMESTAMP")
    private LocalDateTime date; // New field for date

    @Column(name = "transactionId")
    private String transactionId;

    // Default constructor
    public appModel() {}

    // Constructor with parameters
    public appModel(String studentName, String fileName, String printOptions, String status, String contact, 
                    String email, String numPages, String egPages, int numCopies, String paperType, 
                    String color, String pageFormat, LocalDateTime date, String transactionId) {
        this.studentName = studentName;
        this.fileName = fileName;
        this.printOptions = printOptions;
        this.status = status;
        this.contact = contact;
        this.email = email;
        this.numPages = numPages;
        this.egPages = egPages;
        this.numCopies = numCopies;
        this.paperType = paperType;
        this.color = color;
        this.pageFormat = pageFormat;
        this.date = date;
        this.transactionId = transactionId;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getPrintOptions() {
        return printOptions;
    }

    public void setPrintOptions(String printOptions) {
        this.printOptions = printOptions;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumPages() {
        return numPages;
    }

    public void setNumPages(String numPages) {
        this.numPages = numPages;
    }

    public String getEgPages() {
        return egPages;
    }

    public void setEgPages(String egPages) {
        this.egPages = egPages;
    }

    public int getNumCopies() {
        return numCopies;
    }

    public void setNumCopies(int numCopies) {
        this.numCopies = numCopies;
    }

    public String getPaperType() {
        return paperType;
    }

    public void setPaperType(String paperType) {
        this.paperType = paperType;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getPageFormat() {
        return pageFormat;
    }

    public void setPageFormat(String pageFormat) {
        this.pageFormat = pageFormat;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
}
