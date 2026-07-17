/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javafxapplicationitcproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String URL = "jdbc:mysql://localhost:3307/UniversityMangamnetSystem";  
    private static final String user = "root";  
    private static final String pass = "";      

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, user, pass);
    }
}


