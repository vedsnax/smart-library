package com.swayam.smartlib.controller;

import com.swayam.smartlib.dao.BooksDAO;
import com.swayam.smartlib.model.Book;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class BooksController {

    @FXML private TableView<Book> tblBooks;

    @FXML private TableColumn<Book, Integer> colId;
    @FXML private TableColumn<Book, String> colTitle;
    @FXML private TableColumn<Book, String> colAuthor;
    @FXML private TableColumn<Book, String> colCategory;
    @FXML private TableColumn<Book, Boolean> colAvailable;

    @FXML private Label lblCount;

    @FXML private Button btnAdd;
    @FXML private Button btnEdit;
    @FXML private Button btnDelete;

    private ObservableList<Book> bookList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        setupColumns();
        loadBooks();

        btnAdd.setOnAction(e -> openForm(null));
        btnEdit.setOnAction(e -> editSelected());
        btnDelete.setOnAction(e -> deleteSelected());
    }

    private void setupColumns() {
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());

        colTitle.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));

        colAuthor.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getAuthor()));

        colCategory.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getCategory()));

        colAvailable.setCellValueFactory(data ->
                new javafx.beans.property.SimpleBooleanProperty(data.getValue().isAvailable()).asObject());
    }

    // -------------------------
    // LOAD BOOKS FROM DAO
    // -------------------------
    private void loadBooks() {
        bookList.setAll(BooksDAO.getAllBooks());
        tblBooks.setItems(bookList);
        lblCount.setText(bookList.size() + " items");
    }

    private void openForm(Book bookToEdit) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/forms/book_form.fxml"));
            VBox root = loader.load();

            BookFormController controller = loader.getController();

            if (bookToEdit != null) {
                controller.setEditData(bookToEdit);
            }

            controller.setOnSave(this::loadBooks);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(bookToEdit == null ? "Add Book" : "Edit Book");
            stage.setScene(new Scene(root));
            stage.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void editSelected() {
        Book selected = tblBooks.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Select a book to edit.");
            return;
        }

        openForm(selected);
    }

    private void deleteSelected() {
        Book selected = tblBooks.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Select a book to delete.");
            return;
        }

        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setContentText("Delete book: " + selected.getTitle() + "?");
        a.setHeaderText(null);

        if (a.showAndWait().get() != ButtonType.OK)
            return;

        boolean ok = BooksDAO.deleteBook(selected.getId());

        if (ok) {
            showAlert("Book deleted.");
            loadBooks();
        } else {
            showAlert("Failed to delete book!");
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
