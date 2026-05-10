package com.anbusir.servlet;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/dashboard")
public class ListFilesServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pptDir = getServletContext().getRealPath("/WEB-INF/ppts");
        File folder = new File(pptDir);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".ppt") || name.endsWith(".pptx"));
        List<String> fileList = new ArrayList<>();
        if (files != null) {
            for (File f : files) fileList.add(f.getName());
        }
        request.setAttribute("pptFiles", fileList);
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}