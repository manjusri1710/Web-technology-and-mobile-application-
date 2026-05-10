package com.bankapp;

import java.io.IOException;
import java.sql.*;

import javax.servlet.annotation.WebServlet;

import javax.servlet.http.*;

import com.mongodb.client.*;
import org.bson.Document;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

protected void doPost(HttpServletRequest request,
HttpServletResponse response)
throws IOException {

response.setContentType("text/plain");

try {

// ------------------ GET PARAMETERS ------------------
String name = request.getParameter("name");
String email = request.getParameter("email");
String password = request.getParameter("password");

// ------------------ VALIDATION (SECURITY ADDED) ------------------
if (name == null || email == null || password == null ||
name.trim().isEmpty() ||
email.trim().isEmpty() ||
password.trim().isEmpty()) {

response.getWriter().println("ERROR:All fields required");
return;
}

// ------------------ MYSQL CONNECTION ------------------
Connection con = DBConnection.getConnection();

// Check if email already exists
PreparedStatement checkEmail = con.prepareStatement(
"SELECT id FROM users WHERE email=?");

checkEmail.setString(1, email);
ResultSet rsCheck = checkEmail.executeQuery();

if (rsCheck.next()) {
response.getWriter().println("ERROR:Email Already Exists");
con.close();
return;
}

// ------------------ INSERT INTO MYSQL ------------------
PreparedStatement ps = con.prepareStatement(
"INSERT INTO users(name,email,password,balance) VALUES(?,?,?,?)",
Statement.RETURN_GENERATED_KEYS);

ps.setString(1, name);
ps.setString(2, email);
ps.setString(3, password);
ps.setDouble(4, 0.0); // Initial balance = 0

ps.executeUpdate();

// Get generated user_id
ResultSet generatedKeys = ps.getGeneratedKeys();

int userId = 0;
if (generatedKeys.next()) {
userId = generatedKeys.getInt(1);
}

// ------------------ INSERT INTO MONGODB ------------------
MongoClient mongoClient =
MongoClients.create("mongodb://localhost:27017");

MongoDatabase db = mongoClient.getDatabase("bankdb");
MongoCollection<Document> col =
db.getCollection("users");

Document doc = new Document("user_id", userId)
.append("name", name)
.append("email", email)
.append("password", password)
.append("balance", 0.0);

col.insertOne(doc);

mongoClient.close();
con.close();

// ------------------ SUCCESS MESSAGE ------------------
response.getWriter().println(
"SUCCESS: Registration Successful. Your User ID is " + userId +
". Please Login."
);

} catch (Exception e) {

e.printStackTrace();
response.getWriter().println("ERROR:Server Error");
}
}
}