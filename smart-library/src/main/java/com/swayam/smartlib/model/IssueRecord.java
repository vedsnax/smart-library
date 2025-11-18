package com.swayam.smartlib.model;

import java.time.LocalDate;

public class IssueRecord {

    private int id;
    private String bookTitle;
    private String studentName;
    private LocalDate issueDate;
    private LocalDate returnDate;

    public IssueRecord(int id, String bookTitle, String studentName, LocalDate issueDate, LocalDate returnDate) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.studentName = studentName;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getBookTitle() { return bookTitle; }
    public String getStudentName() { return studentName; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getReturnDate() { return returnDate; }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
