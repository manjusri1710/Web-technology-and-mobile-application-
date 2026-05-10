package com.anbusir.servlet;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import com.anbusir.util.LogUtil;

@WebServlet("/edit")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2,   // 2MB
                 maxFileSize = 1024 * 1024 * 10,      // 10MB
                 maxRequestSize = 1024 * 1024 * 50)   // 50MB
public class EditFileServlet extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/edit.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Part filePart = request.getPart("pptFile");
        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
        if (!fileName.endsWith(".ppt") && !fileName.endsWith(".pptx")) {
            request.setAttribute("error", "Only .ppt or .pptx files allowed");
            request.getRequestDispatcher("/edit.jsp").forward(request, response);
            return;
        }
        String pptDir = getServletContext().getRealPath("/WEB-INF/ppts");
        File targetFile = new File(pptDir, fileName);
        filePart.write(targetFile.getAbsolutePath());
        
        String user = (String) request.getSession().getAttribute("user");
        LogUtil.log(getServletContext(), "MODIFY: " + user + " replaced/uploaded " + fileName);
        request.setAttribute("message", "File uploaded successfully: " + fileName);
        request.getRequestDispatcher("/edit.jsp").forward(request, response);
    }
}