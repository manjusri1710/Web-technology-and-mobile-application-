package com.bankapp;

import java.io.IOException;
import java.sql.Connection;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

protected void doGet(HttpServletRequest request,

HttpServletResponse response)
throws IOException {

try {

// ================= SESSION SECURITY =================
HttpSession session = request.getSession(false);

if (session == null || session.getAttribute("user_id") == null) {
response.getWriter().println("ERROR: Invalid Access. Please Login.");
return;
}

// ================= OPTIONAL: Close MongoDB Connection =================
try {
MongoClient mongoClient =
MongoClients.create("mongodb://localhost:27017");

mongoClient.close(); // Proper MongoDB shutdown

} catch (Exception mongoEx) {
mongoEx.printStackTrace();
}

// ================= OPTIONAL: Close SQL Connection =================
try {
Connection con = DBConnection.getConnection();

if (con != null && !con.isClosed()) {
con.close(); // Proper SQL shutdown
}

} catch (Exception sqlEx) {
sqlEx.printStackTrace();
}

// ================= SESSION INVALIDATION =================
session.invalidate();

// ================= PREVENT BACK BUTTON ACCESS =================
response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
response.setHeader("Pragma", "no-cache");
response.setDateHeader("Expires", 0);

// ================= REDIRECT TO LOGIN PAGE =================
response.sendRedirect("bank.html");

} catch (Exception e) {
e.printStackTrace();
response.getWriter().println("ERROR: Logout Failed.");
}
}
}