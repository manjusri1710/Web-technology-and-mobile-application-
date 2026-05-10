package com.game.api;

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

@WebServlet("/SyncScore")
public class SyncScoreServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Get the game data sent by Android
        String player = request.getParameter("player");
        String gameName = request.getParameter("gameName");
        String status = request.getParameter("status"); // Victory or Defeat

        System.out.println("📡 [SERVER LOG] Received Sync Request!");
        System.out.println("Player: " + player + " | Game: " + gameName + " | Status: " + status);

        // 2. SQL Database Synchronization Logic (Simulated for POC)
        try {
            /* 
             * Real JDBC SQL Connection Example:
             * Class.forName("com.mysql.cj.jdbc.Driver");
             * Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dhandam_db", "root", "password");
             * PreparedStatement ps = con.prepareStatement("INSERT INTO player_progress (player, game, status) VALUES (?, ?, ?)");
             * ps.setString(1, player); ps.setString(2, gameName); ps.setString(3, status);
             * ps.executeUpdate();
             */
            System.out.println("💾 [DATABASE] Data Synced to SQL/NoSQL successfully!");
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 3. Send Success Response back to Android
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.print("{\"success\": true, \"message\": \"Progress Synced Across All Platforms!\"}");
        out.flush();
    }
}
