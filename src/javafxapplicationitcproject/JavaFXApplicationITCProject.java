/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML.java to edit this template
 */


package javafxapplicationitcproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class JavaFXApplicationITCProject extends Application {

    private static Stage primaryStage;  

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        Parent root = FXMLLoader.load(getClass().getResource("/javafxapplicationitcproject/FXMLDocument.fxml"));
        
        Scene scene = new Scene(root);
        stage.setTitle("Login & Sign-Up Form");
        stage.setScene(scene);
        stage.show();
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void main(String[] args) {
        launch(args);
    }
}

/*
package javafxapplicationitcproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class JavaFXApplicationITCProject extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Load the student management FXML
            Parent root = FXMLLoader.load(getClass().getResource("/javafxapplicationitcproject/FXMLmangmentSystemPanel.fxml"));
            primaryStage.setTitle("Student Management System");

            // Set and show the scene
            primaryStage.setScene(new Scene(root, 1000, 600)); // adjust size as needed
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
*/




/*
package javafxapplicationitcproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class JavaFXApplicationITCProject extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load FXML from the same package (no leading slash)
        Parent root = FXMLLoader.load(getClass().getResource("FXMLCourse.fxml"));

        primaryStage.setTitle("Course Registration");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}*/














