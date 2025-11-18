package com.swayam.smartlib.model;

import java.time.LocalDate;

public class ReservationRecord {

    private int id;
    private String bookTitle;
    private String studentName;
    private LocalDate reservedOn;

    public ReservationRecord(int id, String bookTitle, String studentName, LocalDate reservedOn) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.studentName = studentName;
        this.reservedOn = reservedOn;
    }

    public int getId() { return id; }
    public String getBookTitle() { return bookTitle; }
    public String getStudentName() { return studentName; }
    public LocalDate getReservedOn() { return reservedOn; }
}
