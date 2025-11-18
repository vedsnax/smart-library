package com.swayam.smartlib.controller;

import com.swayam.smartlib.dao.StudentsDAO;
import com.swayam.smartlib.model.Student;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class StudentFormController {

    @FXML private Label lblFormTitle;
    @FXML private TextField txtName;
    @FXML private TextField txtEmail;
    @FXML private TextField txtCourse;
    @FXML private Button btnSave;
    @FXML private Button btnCancel;

    private boolean editMode = false;
    private int editStudentId;
    private Runnable onSaveCallback;

    @FXML
    public void initialize() {
        btnCancel.setOnAction(e -> close());
        btnSave.setOnAction(e -> saveStudent());
    }

    public void setEditData(Student s) {
        editMode = true;
        editStudentId = s.getId();

        lblFormTitle.setText("Edit Student");

        txtName.setText(s.getName());
        txtEmail.setText(s.getEmail());
        txtCourse.setText(s.getCourse());
    }

    public void setOnSave(Runnable callback) {
        this.onSaveCallback = callback;
    }

    private void saveStudent() {
        String name = txtName.getText();
        String email = txtEmail.getText();
        String course = txtCourse.getText();

        if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
            alert("All fields are required.");
            return;
        }

        if (editMode) {
            // UPDATE student
            Student st = new Student(editStudentId, name, email, course);

            if (StudentsDAO.updateStudent(st)) {
                alert("Student updated successfully!");
            } else {
                alert("Failed to update student.");
            }

        } else {
            // INSERT new student
            Student st = new Student(0, name, email, course);

            if (StudentsDAO.addStudent(st)) {
                alert("Student added successfully!");
            } else {
                alert("Failed to add student.");
            }
        }

        if (onSaveCallback != null)
            onSaveCallback.run();

        close();
    }

    private void close() {
        Stage stage = (Stage) txtName.getScene().getWindow();
        stage.close();
    }

    private void alert(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
