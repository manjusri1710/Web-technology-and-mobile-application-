package com.bankapp;

import java.io.IOException;
import java.sql.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.mongodb.client.*;
import org.bson.Document;
import static com.mongodb.client.model.Filters.eq;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

protected void doPost(HttpServletRequest request,
HttpServletResponse response)
throws IOException {

response.setContentType("text/plain");

try {

// ------------------ GET PARAMETERS ------------------
String email = request.getParameter("email");
String password = request.getParameter("password");

// ------------------ FIELD VALIDATION ------------------
if (email == null || password == null ||
email.trim().isEmpty() ||
password.trim().isEmpty()) {

response.getWriter().println("ERROR:Email and Password required");
return;
}

// ------------------ MYSQL CONNECTION ------------------
Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
"SELECT id, name FROM users WHERE email=? AND password=?");

ps.setString(1, email);
ps.setString(2, password);

ResultSet rs = ps.executeQuery();

if (!rs.next()) {
response.getWriter().println("ERROR:Invalid Email or Password");
con.close();
return;
}

int userId = rs.getInt("id");
String name = rs.getString("name");

// ------------------ OPTIONAL MONGODB CHECK ------------------
MongoClient mongoClient =
MongoClients.create("mongodb://localhost:27017");

MongoDatabase db = mongoClient.getDatabase("bankdb");
MongoCollection<Document> col =
db.getCollection("users");

Document userDoc = col.find(eq("user_id", userId)).first();

if (userDoc == null) {
response.getWriter().println("ERROR:User data mismatch in MongoDB");
mongoClient.close();
con.close();
return;
}

mongoClient.close();

// ------------------ SESSION CREATION ------------------
HttpSession session = request.getSession(true);

session.setAttribute("user_id", userId);
session.setAttribute("user_name", name);

// ADDED (as requested)
session.setAttribute("name", rs.getString("name"));
session.setAttribute("user_id", rs.getInt("id"));

con.close();

// ------------------ SUCCESS ------------------
String userAgent = request.getHeader("User-Agent");

if (userAgent != null && userAgent.contains("Android")) {

response.setContentType("text/plain");
response.getWriter().println("SUCCESS");

} else {

response.sendRedirect("dashboard.jsp");
}

} catch (Exception e) {
e.printStackTrace();
response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
response.getWriter().println("Invalid Email or Password");
}
}
}