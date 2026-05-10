package com.bankapp;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

public static Connection getConnection() throws Exception {

String url = "jdbc:mysql://localhost:3306/bankdb";
String username = "root";
String password = "root"; // change if needed

Class.forName("com.mysql.cj.jdbc.Driver");

return DriverManager.getConnection(url, username, password);
}
}