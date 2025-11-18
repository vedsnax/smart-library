package com.swayam.smartlib.controller;

import com.swayam.smartlib.model.Reservation;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;

public class ReservationsController {

    @FXML private TableView<Reservation> tblReservations;

    @FXML private TableColumn<Reservation, Integer> colId;
    @FXML private TableColumn<Reservation, String> colBook;
    @FXML private TableColumn<Reservation, String> colStudent;
    @FXML private TableColumn<Reservation, LocalDate> colDate;

    @FXML private ComboBox<String> comboBook;
    @FXML private ComboBox<String> comboStudent;

    @FXML private Button btnAdd;
    @FXML private Button btnRemove;

    private ObservableList<Reservation> reservationList = FXCollections.observableArrayList();
    private int nextId = 1;

    @FXML
    public void initialize() {

        colId.setCellValueFactory(data ->
            new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());

        colBook.setCellValueFactory(data ->
            new javafx.beans.property.SimpleStringProperty(data.getValue().getBookTitle()));

        colStudent.setCellValueFactory(data ->
            new javafx.beans.property.SimpleStringProperty(data.getValue().getStudentName()));

        colDate.setCellValueFactory(data ->
            new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getDate()));

        // Sample list
        comboBook.getItems().addAll("Java Programming", "Data Structures", "Clean Code");
        comboStudent.getItems().addAll("Aarav Sharma", "Isha Patel", "Rohit Singh");

        tblReservations.setItems(reservationList);

        btnAdd.setOnAction(e -> addReservation());
        btnRemove.setOnAction(e -> removeReservation());
    }

    private void addReservation() {
        String book = comboBook.getValue();
        String student = comboStudent.getValue();

        if (book == null || student == null) {
            show("Select a book and a student.");
            return;
        }

        reservationList.add(new Reservation(nextId++, book, student, LocalDate.now()));
        show("Reservation added.");
    }

    private void removeReservation() {
        Reservation r = tblReservations.getSelectionModel().getSelectedItem();

        if (r == null) {
            show("Select a reservation to delete.");
            return;
        }

        reservationList.remove(r);
        show("Reservation removed.");
    }

    private void show(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
