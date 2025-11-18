package com.swayam.smartlib.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;

public class MainController {

    @FXML private BorderPane rootLayout;

    @FXML private Button btnDashboard;
    @FXML private Button btnBooks;
    @FXML private Button btnStudents;
    @FXML private Button btnIssues;
    @FXML private Button btnReservations;

    @FXML private AnchorPane contentArea;

    @FXML
    public void initialize() {

        // Load Dashboard by default
        loadPage("dashboard.fxml");
        highlight(btnDashboard);

        btnDashboard.setOnAction(e -> {
            loadPage("dashboard.fxml");
            highlight(btnDashboard);
        });

        btnBooks.setOnAction(e -> {
            loadPage("books.fxml");
            highlight(btnBooks);
        });

        btnStudents.setOnAction(e -> {
            loadPage("students.fxml");
            highlight(btnStudents);
        });

        btnIssues.setOnAction(e -> {
            loadPage("issues.fxml");
            highlight(btnIssues);
        });

        btnReservations.setOnAction(e -> {
            loadPage("reservations.fxml");
            highlight(btnReservations);
        });
    }

    private void loadPage(String fxmlName) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/" + fxmlName));
            Node page = loader.load();
            contentArea.getChildren().setAll(page);

            AnchorPane.setTopAnchor(page, 0.0);
            AnchorPane.setBottomAnchor(page, 0.0);
            AnchorPane.setLeftAnchor(page, 0.0);
            AnchorPane.setRightAnchor(page, 0.0);

        } catch (Exception e) {
            e.printStackTrace();
            showError("Failed to load: " + fxmlName + "\n" + e.getMessage());
        }
    }

    private void highlight(Button selected) {
        Button[] all = {btnDashboard, btnBooks, btnStudents, btnIssues, btnReservations};

        for (Button b : all)
            b.setStyle("-fx-background-color:#4a90e2; -fx-text-fill:white; -fx-font-size:15px; -fx-background-radius:6;");

        selected.setStyle("-fx-background-color:#cfe5ff; -fx-text-fill:black; -fx-font-size:15px; -fx-background-radius:6;");
    }

    private void showError(String msg) {
        System.err.println(msg);
    }
}
