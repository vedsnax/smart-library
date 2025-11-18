package com.swayam.smartlib.controller;

import com.swayam.smartlib.dao.StudentsDAO;
import com.swayam.smartlib.model.Student;

import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class StudentsController {

    @FXML private TableView<Student> tblStudents;

    @FXML private TableColumn<Student, Integer> colId;
    @FXML private TableColumn<Student, String> colName;
    @FXML private TableColumn<Student, String> colEmail;
    @FXML private TableColumn<Student, String> colCourse;

    @FXML private Button btnAdd;
    @FXML private Button btnEdit;
    @FXML private Button btnDelete;

    @FXML private Label lblCount;

    private ObservableList<Student> studentList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        setupColumns();
        loadStudents();

        btnAdd.setOnAction(e -> openForm(null));
        btnEdit.setOnAction(e -> editSelected());
        btnDelete.setOnAction(e -> deleteSelected());
    }

    private void setupColumns() {
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());

        colName.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        colEmail.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getEmail()));

        colCourse.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getCourse()));
    }

    // -------------------------
    // LOAD STUDENTS FROM DAO
    // -------------------------
    private void loadStudents() {
        studentList.setAll(StudentsDAO.getAllStudents());
        tblStudents.setItems(studentList);
        lblCount.setText(studentList.size() + " items");
    }

    private void openForm(Student selected) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/forms/student_form.fxml"));
            VBox root = loader.load();

            StudentFormController ctrl = loader.getController();

            if (selected != null)
                ctrl.setEditData(selected);

            ctrl.setOnSave(this::loadStudents);

            Stage st = new Stage();
            st.initModality(Modality.APPLICATION_MODAL);
            st.setTitle(selected == null ? "Add Student" : "Edit Student");
            st.setScene(new Scene(root));
            st.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void editSelected() {
        Student s = tblStudents.getSelectionModel().getSelectedItem();

        if (s == null) {
            tell("Select a student to edit.");
            return;
        }

        openForm(s);
    }

    private void deleteSelected() {
        Student s = tblStudents.getSelectionModel().getSelectedItem();

        if (s == null) {
            tell("Select a student to delete.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setHeaderText(null);
        confirm.setContentText("Delete student: " + s.getName() + "?");

        if (confirm.showAndWait().get() != ButtonType.OK)
            return;

        boolean ok = StudentsDAO.deleteStudent(s.getId());

        if (ok) {
            tell("Student deleted.");
            loadStudents();
        } else {
            tell("Failed to delete student.");
        }
    }

    private void tell(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
