package com.bankapp;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException; // Added
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// itextpdf imports
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

@WebServlet("/downloadStatement")
public class DownloadStatementServlet extends HttpServlet {
    private static final long serialVersionUID = 1L; // Added for best practice

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException { // Added ServletException

        Connection con = null; // Defined outside to ensure closing
        Document document = new Document();

        try {
            // ================= SESSION SECURITY =================
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("user_id") == null) {
                response.sendRedirect("bank.html");
                return;
            }

            int userId = (int) session.getAttribute("user_id");

            // ================= RESPONSE SETTINGS =================
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=statement.pdf");

            // ================= CREATE PDF =================
            PdfWriter.getInstance(document, response.getOutputStream());
            document.open();

            Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Paragraph title = new Paragraph("Bank Account Statement", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("User ID: " + userId));
            document.add(new Paragraph("Generated on: " + new java.util.Date()));
            document.add(new Paragraph(" "));

            // ================= TABLE =================
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);

            // Header Cells
            table.addCell("Txn ID");
            table.addCell("Type");
            table.addCell("Amount");
            table.addCell("Date");

            // ================= DATABASE CONNECTION =================
            // Note: If your file is named DBConnections.java, change this to DBConnections
            con = DBConnection.getConnection();

            // FIXED LINE: String concatenation for the multi-line query
            String query = "SELECT txn_id, type, amount, date FROM transactions " +
                           "WHERE user_id=? ORDER BY date DESC";
            
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                table.addCell(String.valueOf(rs.getInt("txn_id")));
                table.addCell(rs.getString("type"));
                table.addCell("Rs. " + rs.getDouble("amount")); // Using Rs. for standard encoding
                table.addCell(rs.getString("date"));
            }

            document.add(table);
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Thank you for banking with us."));

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close resources properly
            if (document.isOpen()) {
                document.close();
            }
            try {
                if (con != null) con.close();
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
    }
}