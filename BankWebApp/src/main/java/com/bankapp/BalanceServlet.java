package com.bankapp;

import java.io.IOException;
import java.sql.*;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.mongodb.client.*;
import org.bson.Document;
import static com.mongodb.client.model.Filters.eq;

@WebServlet("/balance")
public class BalanceServlet extends HttpServlet {

protected void doGet(HttpServletRequest request,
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

// ------------------ MYSQL CONNECTION ------------------
Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
"SELECT balance FROM users WHERE id=?");

ps.setInt(1, userId);
ResultSet rs = ps.executeQuery();

if (!rs.next()) {
response.getWriter().println("ERROR:Invalid User");
con.close();
return;
}

double baseBalance = rs.getDouble("balance");

// ------------------ MONGODB CONNECTION ------------------
MongoClient mongoClient =
MongoClients.create("mongodb://localhost:27017");

MongoDatabase db = mongoClient.getDatabase("bankdb");
MongoCollection<Document> col =
db.getCollection("transactions");

double totalDeposit = 0;
double totalWithdraw = 0;

for (Document doc : col.find(eq("user_id", userId))) {

String type = doc.getString("type");
Double amountObj = doc.getDouble("amount");

if (type != null && amountObj != null) {

double amount = amountObj;

if (type.equals("DEPOSIT")) {
totalDeposit += amount;
} else if (type.equals("WITHDRAW")) {
totalWithdraw += amount;
}
}
}

mongoClient.close();
con.close();

// ------------------ FINAL BALANCE ------------------
double finalBalance = baseBalance;

response.getWriter()
.println("FINAL BALANCE: " + finalBalance);

} catch (Exception e) {

e.printStackTrace();
response.getWriter().println("ERROR:Server Error");
}
}
}