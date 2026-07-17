package javafxapplicationitcproject;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement; 

public class FXMLCourseController {

    @FXML
    private TextField id;

    @FXML
    private TextField name;

    @FXML
    private TextField course;

    @FXML
    private TextField term;

    @FXML
    private Button REG;

    @FXML
    private Button DROP;

    @FXML
    private TableView<StudentCourse> tableView;

    @FXML
    private TableColumn<StudentCourse, Integer> colid;

    @FXML
    private TableColumn<StudentCourse, String> colname;

    @FXML
    private TableColumn<StudentCourse, String> colcourse;

    @FXML
    private TableColumn<StudentCourse, String> colterm;

    private ObservableList<StudentCourse> courseList;

    @FXML
    //Connects table columns
    public void initialize() {
        colid.setCellValueFactory(new PropertyValueFactory<>("id"));
        colname.setCellValueFactory(new PropertyValueFactory<>("name"));
        colcourse.setCellValueFactory(new PropertyValueFactory<>("course"));
        colterm.setCellValueFactory(new PropertyValueFactory<>("term"));

        courseList = FXCollections.observableArrayList();
        tableView.setItems(courseList);

        loadCoursesFromDatabase();
    }

    @FXML
    private void RegistarCourse(ActionEvent event) {
        System.out.println("Register button clicked!"); 

        if (id.getText().isEmpty() || name.getText().isEmpty() ||
                course.getText().isEmpty() || term.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please fill in all fields");
            return;
        }

        String stuIdStr = id.getText().trim();
        String stuName = name.getText().trim();
        String courseName = course.getText().trim();
        String courseTerm = term.getText().trim();

        int stuId;
        try {
            stuId = Integer.parseInt(stuIdStr);
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Student ID must be a number");
            return;
        }

        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);

            String sql = "insert into course_registration (stu_id, stu_name, course_name, term) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, stuId);
            stmt.setString(2, stuName);
            stmt.setString(3, courseName);
            stmt.setString(4, courseTerm);

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                conn.commit();
                System.out.println("Insert successful!");

                StudentCourse sc = new StudentCourse(stuId, stuName, courseName, courseTerm);
                courseList.add(sc);
                clearFields();
            } else {
                conn.rollback();
                showAlert(Alert.AlertType.ERROR, "Insert Error", "Failed to insert course");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to insert data: " + e.getMessage());
        }
    }

    @FXML
    private void DropCourse(ActionEvent event) {
        StudentCourse selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try (Connection conn = Database.getConnection()) {
                String sql = "delete from course_registration where stu_id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, selected.getId());

                int rowsDeleted = stmt.executeUpdate();
                if (rowsDeleted > 0) {
                    courseList.remove(selected);
                    System.out.println("Deleted from database and UI");
                } else {
                    showAlert(Alert.AlertType.ERROR, "Delete Error", "Failed to delete course");
                }

            } catch (SQLException e) {
                e.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to delete course: " + e.getMessage());
            }
        } else {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a course to drop");
        }
    }

    private void loadCoursesFromDatabase() {
        courseList.clear();
        try (Connection conn = Database.getConnection()) {
            String sql = "select stu_id, stu_name, course_name, term from course_registration";
            Statement stmt = conn.createStatement(); 
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int stuId = rs.getInt("stu_id");
                String stuName = rs.getString("stu_name");
                String courseName = rs.getString("course_name");
                String courseTerm = rs.getString("term");

                StudentCourse sc = new StudentCourse(stuId, stuName, courseName, courseTerm);
                courseList.add(sc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to load courses: " + e.getMessage());
        }
    }

    private void clearFields() {
        id.clear();
        name.clear();
        course.clear();
        term.clear();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }
}
