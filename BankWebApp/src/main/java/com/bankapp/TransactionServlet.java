package com.bankapp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.ServletException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.mongodb.client.*;
import com.mongodb.client.model.Filters;

// ⚠ DO NOT import org.bson.Document directly (conflict)
// We will use fully qualified name instead

// iText 5 imports
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.PdfWriter;

@WebServlet("/transactions")
public class TransactionServlet extends HttpServlet {

protected void doGet(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {

try {

// ================= SESSION SECURITY =================
HttpSession session = request.getSession(false);

if (session == null || session.getAttribute("user_id") == null) {
response.getWriter().println("ERROR: Please Login First");
return;
}

int userId = (int) session.getAttribute("user_id");

String fromDate = request.getParameter("from");
String toDate = request.getParameter("to");
String download = request.getParameter("download");

Connection con = DBConnection.getConnection();

// ================= GET USER DETAILS =================
PreparedStatement userPs = con.prepareStatement(
"SELECT name,email,balance FROM users WHERE id=?");
userPs.setInt(1, userId);

ResultSet userRs = userPs.executeQuery();

if (!userRs.next()) {
response.getWriter().println("ERROR: Invalid User");
con.close();
return;
}

String name = userRs.getString("name");
String email = userRs.getString("email");
double balance = userRs.getDouble("balance");

// ================= FILTER QUERY =================
String sql = "SELECT * FROM transactions WHERE user_id=?";

if (fromDate != null && toDate != null &&
!fromDate.isEmpty() && !toDate.isEmpty()) {

sql += " AND DATE(date) BETWEEN ? AND ?";

}

PreparedStatement ps = con.prepareStatement(sql);
ps.setInt(1, userId);

if (fromDate != null && toDate != null &&
!fromDate.isEmpty() && !toDate.isEmpty()) {

ps.setString(2, fromDate);
ps.setString(3, toDate);
}

ResultSet rs = ps.executeQuery();

double totalDeposit = 0;
double totalWithdraw = 0;

// ================= PDF DOWNLOAD =================
if ("pdf".equalsIgnoreCase(download)) {

response.setContentType("application/pdf");
response.setHeader("Content-Disposition",
"attachment; filename=TransactionReport.pdf");

Document pdfDocument = new Document(); // renamed variable
PdfWriter.getInstance(pdfDocument, response.getOutputStream());

pdfDocument.open();

pdfDocument.add(new Paragraph("===== BANK TRANSACTION REPORT ====="));
pdfDocument.add(new Paragraph(" "));

pdfDocument.add(new Paragraph("User ID: " + userId));
pdfDocument.add(new Paragraph("Name: " + name));
pdfDocument.add(new Paragraph("Email: " + email));
pdfDocument.add(new Paragraph("Current Balance: " + balance));
pdfDocument.add(new Paragraph(" "));
pdfDocument.add(new Paragraph("Transactions: "));
pdfDocument.add(new Paragraph(" "));

while (rs.next()) {

double amount = rs.getDouble("amount");
String type = rs.getString("type");
Timestamp date = rs.getTimestamp("date");

if ("DEPOSIT".equalsIgnoreCase(type))
totalDeposit += amount;
else if ("WITHDRAW".equalsIgnoreCase(type))
totalWithdraw += amount;

pdfDocument.add(new Paragraph(
"TxnID: " + rs.getInt("txn_id") +
" | " + type +
" | Amount: " + amount +
" | Date: " + date));
}

pdfDocument.add(new Paragraph(" "));
pdfDocument.add(new Paragraph("Total Deposit: " + totalDeposit));
pdfDocument.add(new Paragraph("Total Withdraw: " + totalWithdraw));
pdfDocument.add(new Paragraph(" "));
pdfDocument.add(new Paragraph("===== END OF REPORT ====="));

pdfDocument.close();
con.close();
return;
}

// ================= NORMAL HTML VIEW =================
response.setContentType("text/html");
PrintWriter out = response.getWriter();

out.println("<h2>Transaction History</h2>");
out.println("<p>User: " + name + " (" + email + ")</p>");
out.println("<p>Current Balance: " + balance + "</p><br>");

while (rs.next()) {

double amount = rs.getDouble("amount");
String type = rs.getString("type");

if ("DEPOSIT".equalsIgnoreCase(type))
totalDeposit += amount;
else if ("WITHDRAW".equalsIgnoreCase(type))
totalWithdraw += amount;

out.println("Txn ID: " + rs.getInt("txn_id")
+ " | Amount: " + amount
+ " | Type: " + type
+ " | Date: " + rs.getTimestamp("date"));
out.println("<br><br>");
}

out.println("<br>Total Deposit: " + totalDeposit);
out.println("<br>Total Withdraw: " + totalWithdraw);

con.close();

} catch (Exception e) {
e.printStackTrace();
response.getWriter().println("ERROR: Server Error");
}
}
}