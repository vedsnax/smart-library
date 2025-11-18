package com.swayam.smartlib.controller;

import com.swayam.smartlib.dao.BooksDAO;
import com.swayam.smartlib.dao.StudentsDAO;
import com.swayam.smartlib.dao.IssuesDAO;
import com.swayam.smartlib.model.Book;
import com.swayam.smartlib.model.Student;
import com.swayam.smartlib.model.IssueRecord;

import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class IssuesController {

    @FXML private ComboBox<String> comboBook;
    @FXML private ComboBox<String> comboStudent;

    @FXML private Button btnIssue;
    @FXML private Button btnReturn;

    @FXML private TableView<IssueRecord> tblIssues;

    @FXML private TableColumn<IssueRecord, Integer> colId;
    @FXML private TableColumn<IssueRecord, String> colBook;
    @FXML private TableColumn<IssueRecord, String> colStudent;
    @FXML private TableColumn<IssueRecord, LocalDate> colIssueDate;
    @FXML private TableColumn<IssueRecord, LocalDate> colReturnDate;

    private Map<String, Integer> bookMap = new HashMap<>();
    private Map<String, Integer> studentMap = new HashMap<>();

    private ObservableList<IssueRecord> issueList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        setupColumns();
        loadBooks();
        loadStudents();
        loadIssues();

        btnIssue.setOnAction(e -> issueBook());
        btnReturn.setOnAction(e -> returnBook());
    }

    private void setupColumns() {
        colId.setCellValueFactory(d -> new javafx.beans.property.SimpleIntegerProperty(d.getValue().getId()).asObject());
        colBook.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getBookTitle()));
        colStudent.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getStudentName()));
        colIssueDate.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getIssueDate()));
        colReturnDate.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getReturnDate()));
    }

    private void loadBooks() {
        comboBook.getItems().clear();
        bookMap.clear();

        for (Book b : BooksDAO.getAllBooks()) {
            comboBook.getItems().add(b.getTitle());
            bookMap.put(b.getTitle(), b.getId());
        }
    }

    private void loadStudents() {
        comboStudent.getItems().clear();
        studentMap.clear();

        for (Student s : StudentsDAO.getAllStudents()) {
            comboStudent.getItems().add(s.getName());
            studentMap.put(s.getName(), s.getId());
        }
    }

    private void loadIssues() {
        issueList.setAll(IssuesDAO.getAllIssues());
        tblIssues.setItems(issueList);
    }

    private void issueBook() {
        String bookTitle = comboBook.getValue();
        String studentName = comboStudent.getValue();

        if (bookTitle == null || studentName == null) {
            show("Select both a book and a student.");
            return;
        }

        int bookId = bookMap.get(bookTitle);
        int studentId = studentMap.get(studentName);

        if (IssuesDAO.issueBook(bookId, studentId)) {
            show("Book issued successfully!");
            loadIssues();
        } else {
            show("Failed to issue book.");
        }
    }

    private void returnBook() {
        IssueRecord selected = tblIssues.getSelectionModel().getSelectedItem();

        if (selected == null) {
            show("Select a record to return.");
            return;
        }

        if (IssuesDAO.returnBook(selected.getId())) {
            show("Book returned successfully!");
            loadIssues();
        } else {
            show("Failed to return book.");
        }
    }

    private void show(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
