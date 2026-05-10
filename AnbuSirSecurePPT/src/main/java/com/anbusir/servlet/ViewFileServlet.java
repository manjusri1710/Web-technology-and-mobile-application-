package com.anbusir.servlet;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.anbusir.util.LogUtil;

@WebServlet("/view")
public class ViewFileServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String filename = request.getParameter("file");
        if (filename == null || filename.contains("..")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        String pptDir = getServletContext().getRealPath("/WEB-INF/ppts");
        File file = new File(pptDir, filename);
        if (!file.exists()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        String user = (String) request.getSession().getAttribute("user");
        LogUtil.log(getServletContext(), "VIEW: " + user + " viewed " + filename);
        
        response.setContentType(getServletContext().getMimeType(filename));
        response.setHeader("Content-Disposition", "inline; filename=\"" + filename + "\"");
        try (FileInputStream fis = new FileInputStream(file);
             OutputStream os = response.getOutputStream()) {
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
        }
    }
}