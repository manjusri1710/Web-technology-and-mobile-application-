package com.bankapp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/api/transactions")
public class TransactionsApiServlet extends HttpServlet {

protected void doGet(HttpServletRequest request,
HttpServletResponse response)
throws ServletException, IOException {

HttpSession session = request.getSession(false);

if (session == null || session.getAttribute("user_id") == null) {
response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
return;
}

int userId = (int) session.getAttribute("user_id");

response.setContentType("application/json");
PrintWriter out = response.getWriter();

try {

Class.forName("com.mysql.cj.jdbc.Driver");

Connection conn = DriverManager.getConnection(
"jdbc:mysql://localhost:3306/bankdb",
"root",
"0000"
);

PreparedStatement ps = conn.prepareStatement(
"SELECT type, amount, date FROM transactions WHERE user_id=? ORDER BY date DESC"
);

ps.setInt(1, userId);

ResultSet rs = ps.executeQuery();

StringBuilder json = new StringBuilder();
json.append("[");

boolean first = true;

while (rs.next()) {

if (!first) json.append(",");
first = false;

json.append("{")
.append("\"type\":\"").append(rs.getString("type")).append("\",")
.append("\"amount\":").append(rs.getDouble("amount")).append(",")
.append("\"date\":\"").append(rs.getTimestamp("date")).append("\"")
.append("}");
}

json.append("]");

out.print(json.toString());

conn.close();

} catch (Exception e) {
e.printStackTrace();
}
}
}