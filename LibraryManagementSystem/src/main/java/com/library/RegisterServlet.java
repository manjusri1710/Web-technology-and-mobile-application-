package com.library;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // 1. Retrieve data from the request object
        String fname = request.getParameter("fname");
        String lname = request.getParameter("lname");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String mobile = request.getParameter("mobile");
        String address = request.getParameter("address");

        try {
            // 2. Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 3. Establish Connection (Check your DB name and password)
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/librarydb?useSSL=false&serverTimezone=UTC",
                "root",
                "root"
            );

            // 4. Create Prepared Statement
            String sql = "INSERT INTO users(fname, lname, email, password, mobile, address) VALUES (?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, fname);
            ps.setString(2, lname);
            ps.setString(3, email);
            ps.setString(4, password);
            ps.setString(5, mobile);
            ps.setString(6, address);

            // 5. Execute Update
            int result = ps.executeUpdate();

            if (result > 0) {
                out.println("<html><body>");
                out.println("<h2 style='color:green'>Registration Successful!</h2>");
                out.println("<p>Welcome, " + fname + " " + lname + "</p>");
                out.println("<a href='register.jsp'>Register another user</a>");
                out.println("</body></html>");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3 style='color:red'>Error Occurred: " + e.getMessage() + "</h3>");
        }
    }
}