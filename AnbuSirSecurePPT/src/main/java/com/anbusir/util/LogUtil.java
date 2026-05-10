package com.anbusir.util;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.servlet.ServletContext;

public class LogUtil {
    private static final String LOG_FILE = "/WEB-INF/logs/audit.log";
    
    public static void log(ServletContext context, String message) {
        String realPath = context.getRealPath(LOG_FILE);
        try (FileWriter fw = new FileWriter(realPath, true);
             PrintWriter pw = new PrintWriter(fw)) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            pw.println(timestamp + " - " + message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}