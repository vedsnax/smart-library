package com.swayam.smartlib.controller;

import com.swayam.smartlib.dao.DashboardDAO;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {

    @FXML private Label lblTotalBooks;
    @FXML private Label lblIssuedBooks;
    @FXML private Label lblAvailableBooks;
    @FXML private Label lblStudents;

    @FXML
    public void initialize() {
        loadStats();
    }

    private void loadStats() {
        lblTotalBooks.setText(String.valueOf(DashboardDAO.getTotalBooks()));
        lblIssuedBooks.setText(String.valueOf(DashboardDAO.getIssuedBooks()));
        lblAvailableBooks.setText(String.valueOf(DashboardDAO.getAvailableBooks()));
        lblStudents.setText(String.valueOf(DashboardDAO.getTotalStudents()));
    }
}
