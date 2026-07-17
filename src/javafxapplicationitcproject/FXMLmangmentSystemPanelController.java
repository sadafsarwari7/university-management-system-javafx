/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package javafxapplicationitcproject;

import java.io.IOException;
import java.sql.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.scene.Node;

public class FXMLmangmentSystemPanelController {

    @FXML private Label userId;
    @FXML private TextField firstName;
    @FXML private TextField lastName;
    @FXML private TextField email;
    @FXML private RadioButton rbMale;
    @FXML private RadioButton rbFemale;
    @FXML private TableView<Student> userTable;
    @FXML private TableColumn<Student, Integer> colUserId;
    @FXML private TableColumn<Student, String> colFirstName;
    @FXML private TableColumn<Student, String> colLastName;
    @FXML private TableColumn<Student, String> colGender;
    @FXML private TableColumn<Student, String> colEmail;

    private ToggleGroup gender;
    private ObservableList<Student> studentList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        gender = new ToggleGroup();
        rbMale.setToggleGroup(gender);
        rbFemale.setToggleGroup(gender);
        rbMale.setSelected(true);

        colUserId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        colGender.setCellValueFactory(new PropertyValueFactory<>("gender"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        loadStudents();

        userTable.setOnMouseClicked(this::tableRowClicked);
    }

    private void tableRowClicked(MouseEvent event) {
        Student selected = userTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            userId.setText(String.valueOf(selected.getId()));
            firstName.setText(selected.getFirstName());
            lastName.setText(selected.getLastName());
            email.setText(selected.getEmail());
            if ("Male".equalsIgnoreCase(selected.getGender())) {
                rbMale.setSelected(true);
            } else {
                rbFemale.setSelected(true);
            }
        }
    }

    @FXML
    private void insertUser(ActionEvent event) {
        String fName = firstName.getText();
        String lName = lastName.getText();
        String mail = email.getText();
        String gen = rbMale.isSelected() ? "Male" : "Female";

        if (fName.isEmpty() || lName.isEmpty() || mail.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter all fields.");
            return;
        }

        String sql = "insert into student (firstName, lastName, gender, email) VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, fName);
            stmt.setString(2, lName);
            stmt.setString(3, gen);
            stmt.setString(4, mail);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Student inserted successfully.");
                clearFields();
                loadStudents();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    private void updateUser(ActionEvent event) {
        String idText = userId.getText();
        if (idText == null || idText.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "No Selection", "Please select a student to update.");
            return;
        }

        int id = Integer.parseInt(idText);
        String fName = firstName.getText();
        String lName = lastName.getText();
        String mail = email.getText();
        String gen = rbMale.isSelected() ? "Male" : "Female";

        if (fName.isEmpty() || lName.isEmpty() || mail.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter all fields.");
            return;
        }

        String sql = "update student set firstName = ?, lastName = ?, gender = ?, email = ? WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, fName);
            stmt.setString(2, lName);
            stmt.setString(3, gen);
            stmt.setString(4, mail);
            stmt.setInt(5, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Student datat updated succesfully.");
                clearFields();
                loadStudents();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    private void deleteUsers(ActionEvent event) {
        String idText = userId.getText();
        if (idText == null || idText.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "No Selection", "Please select a student to delete.");
            return;
        }

        int id = Integer.parseInt(idText);
        String sql = "delete from student where id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Student data deleted successfully.");
                clearFields();
                loadStudents();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    
    
    @FXML
    private void openCourse(ActionEvent event) {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("FXMLCourse.fxml"));
        Parent courseRoot = loader.load();
        Scene scene = new Scene(courseRoot);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
    } catch (IOException e) {
        e.printStackTrace();
    }
}


    private void loadStudents() {
        studentList.clear();

        String sql = "select * from student";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String fName = rs.getString("firstName");
                String lName = rs.getString("lastName");
                String gen = rs.getString("gender");
                String mail = rs.getString("email");

                studentList.add(new Student(id, fName, lName, gen, mail));
            }

            userTable.setItems(studentList);

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    private void clearFields() {
        userId.setText("");
        firstName.clear();
        lastName.clear();
        email.clear();
        rbMale.setSelected(true);
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    @FXML
    private void exit(ActionEvent event) {
        System.exit(0);
    }
}
