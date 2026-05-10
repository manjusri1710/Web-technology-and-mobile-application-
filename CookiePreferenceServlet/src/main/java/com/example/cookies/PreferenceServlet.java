package com.example.cookies;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class PreferenceServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String theme = request.getParameter("theme");
        String language = request.getParameter("language");

        // Create cookies
        Cookie themeCookie = new Cookie("theme", theme);
        Cookie languageCookie = new Cookie("language", language);

        themeCookie.setMaxAge(24 * 60 * 60);
        languageCookie.setMaxAge(24 * 60 * 60);

        themeCookie.setPath("/");
        languageCookie.setPath("/");

        response.addCookie(themeCookie);
        response.addCookie(languageCookie);

        // Redirect to GET method
        response.sendRedirect("preferences");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String theme = "Light";
        String language = "English";

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("theme")) {
                    theme = c.getValue();
                }
                if (c.getName().equals("language")) {
                    language = c.getValue();
                }
            }
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Apply theme style
        String bgColor = "white";
        String textColor = "black";

        if (theme.equals("Dark")) {
            bgColor = "black";
            textColor = "white";
        }

        out.println("<html>");
        out.println("<body style='background-color:" + bgColor + "; color:" + textColor + ";'>");

        out.println("<h2>Your Saved Preferences</h2>");
        out.println("<p><strong>Theme:</strong> " + theme + "</p>");
        out.println("<p><strong>Language:</strong> " + language + "</p>");
        out.println("<br>");
        out.println("<a href='Preferences.html'>Change Preferences</a>");

        out.println("</body></html>");
    }
}
