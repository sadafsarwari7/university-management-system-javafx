/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML.java to edit this template
 */
package javafxapplicationitcproject;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.event.ActionEvent;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FXMLDocumentController {

    @FXML
    private PasswordField logPass;

    @FXML
    private TextField logUsername;

    @FXML
    private Button loginbtn;

    @FXML
    private TextField signEmail;

    @FXML
    private TextField signName;

    @FXML
    private PasswordField signPass;

    @FXML
    private Button signbtn;

    
    @FXML
    private void handleLogButtonAction(ActionEvent event) {
    String username = logUsername.getText();
    String password = logPass.getText();

    if (username.isEmpty() || password.isEmpty()) {
        System.out.println("Please enter username and password.");
        return;
    }

    try (Connection conn = Database.getConnection()) {
        String sql = "select * from users where name = ? AND password = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, username);
        pstmt.setString(2, password);

        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            System.out.println("Login successful! Welcome " + username);

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/javafxapplicationitcproject/FXMLmangmentSystemPanel.fxml"));
                Parent root = loader.load();

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("AUAF Students Management System");
                stage.show();

            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Failed to load the management panel FXML.");
            }

        } else {
            System.out.println("Login failed! Invalid username or password.");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}


    @FXML
    private void handleSignButtonAction(ActionEvent event) {
        String name = signName.getText();
        String email = signEmail.getText();
        String password = signPass.getText();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            System.out.println("Please fill all sign-up fields.");
            return;
        }

        try (Connection conn = Database.getConnection()) {
            String sql = "insert into users (name, email, password) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, password);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Sign-up successful! You can now log in.");
            } else {
                System.out.println("Sign-up failed. Try again.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
