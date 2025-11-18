package com.swayam.smartlib.controller;

import com.swayam.smartlib.dao.BooksDAO;
import com.swayam.smartlib.model.Book;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class BookFormController {

    @FXML private Label lblFormTitle;
    @FXML private TextField txtTitle;
    @FXML private TextField txtAuthor;
    @FXML private TextField txtCategory;
    @FXML private Button btnSave;
    @FXML private Button btnCancel;

    private boolean editMode = false;
    private int editBookId;
    private Runnable onSaveCallback;

    @FXML
    public void initialize() {
        btnCancel.setOnAction(e -> close());
        btnSave.setOnAction(e -> saveBook());
    }

    public void setEditData(Book b) {
        editMode = true;
        editBookId = b.getId();

        lblFormTitle.setText("Edit Book");

        txtTitle.setText(b.getTitle());
        txtAuthor.setText(b.getAuthor());
        txtCategory.setText(b.getCategory());
    }

    public void setOnSave(Runnable callback) {
        this.onSaveCallback = callback;
    }

    private void saveBook() {
        String title = txtTitle.getText();
        String author = txtAuthor.getText();
        String category = txtCategory.getText();

        if (title.isEmpty() || author.isEmpty() || category.isEmpty()) {
            showAlert("All fields are required.");
            return;
        }

        if (editMode) {
            // UPDATE existing book
            Book updated = new Book(editBookId, title, author, category, true);
            
            if (BooksDAO.updateBook(updated)) {
                showAlert("Book updated successfully!");
            } else {
                showAlert("Failed to update book.");
            }

        } else {
            // INSERT new book
            Book newBook = new Book(0, title, author, category, true);

            if (BooksDAO.addBook(newBook)) {
                showAlert("Book added successfully!");
            } else {
                showAlert("Failed to add book.");
            }
        }

        // Refresh book list on main page
        if (onSaveCallback != null)
            onSaveCallback.run();

        close();
    }

    private void close() {
        Stage stage = (Stage) txtTitle.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
