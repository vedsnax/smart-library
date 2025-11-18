package com.swayam.smartlib.model;

import java.time.LocalDate;

public class Reservation {

    private int id;
    private String bookTitle;
    private String studentName;
    private LocalDate date;

    public Reservation(int id, String bookTitle, String studentName, LocalDate date) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.studentName = studentName;
        this.date = date;
    }

    public int getId() { return id; }
    public String getBookTitle() { return bookTitle; }
    public String getStudentName() { return studentName; }
    public LocalDate getDate() { return date; }

    public void setDate(LocalDate date) { this.date = date; }
}
