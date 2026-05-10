package com.bankapp;

import java.io.IOException;
import java.sql.*;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.mongodb.client.*;
import org.bson.Document;

@WebServlet("/withdraw")
public class WithdrawServlet extends HttpServlet {

protected void doPost(HttpServletRequest request,
HttpServletResponse response)
throws IOException {

response.setContentType("text/plain");

try {

// ------------------ SESSION SECURITY ------------------
HttpSession session = request.getSession(false);

if (session == null || session.getAttribute("user_id") == null) {
response.getWriter().println("ERROR:Please Login First");
return;
}

int userId = (int) session.getAttribute("user_id");

// ------------------ AMOUNT VALIDATION ------------------
String amountParam = request.getParameter("amount");

if (amountParam == null || amountParam.trim().isEmpty()) {
response.getWriter().println("ERROR:Amount Required");
return;
}

double amount;

try {
amount = Double.parseDouble(amountParam);
} catch (NumberFormatException e) {
response.getWriter().println("ERROR:Invalid Amount Format");
return;
}

if (amount <= 0) {
response.getWriter().println("ERROR:Invalid Amount");
return;
}

// ------------------ MYSQL CONNECTION ------------------
Connection con = DBConnection.getConnection();

// Check user and get balance
PreparedStatement checkUser = con.prepareStatement(
"SELECT balance FROM users WHERE id=?");

checkUser.setInt(1, userId);
ResultSet rsCheck = checkUser.executeQuery();

if (!rsCheck.next()) {
response.getWriter().println("ERROR:Invalid User");
con.close();
return;
}

double currentBalance = rsCheck.getDouble("balance");

if (amount > currentBalance) {
response.getWriter().println("ERROR:Insufficient Balance");
con.close();
return;
}

// Update balance

PreparedStatement ps = con.prepareStatement(
"UPDATE users SET balance=balance-? WHERE id=?");

ps.setDouble(1, amount);
ps.setInt(2, userId);
ps.executeUpdate();

// Insert MySQL transaction
PreparedStatement ps2 = con.prepareStatement(
"INSERT INTO transactions(user_id,amount,type) VALUES(?,?,?)");

ps2.setInt(1, userId);
ps2.setDouble(2, amount);
ps2.setString(3, "WITHDRAW");
ps2.executeUpdate();

// ------------------ MONGODB INSERT ------------------
MongoClient mongoClient =
MongoClients.create("mongodb://localhost:27017");

MongoDatabase db = mongoClient.getDatabase("bankdb");
MongoCollection<Document> col =
db.getCollection("transactions");

Document doc = new Document("user_id", userId)
.append("amount", amount)
.append("type", "WITHDRAW");

col.insertOne(doc);

mongoClient.close();

// ------------------ GET UPDATED BALANCE ------------------
PreparedStatement ps3 = con.prepareStatement(
"SELECT balance FROM users WHERE id=?");

ps3.setInt(1, userId);
ResultSet rs = ps3.executeQuery();

if (rs.next()) {
double updatedBalance = rs.getDouble("balance");
response.getWriter()
.println("SUCCESS: Updated Balance = " + updatedBalance);
}

con.close();

} catch (Exception e) {
e.printStackTrace();
response.getWriter().println("ERROR:Server Error");
}
}
}