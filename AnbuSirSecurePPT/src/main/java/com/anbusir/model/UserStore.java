package com.anbusir.model;

import java.util.HashMap;
import java.util.Map;

public class UserStore {
    private static final Map<String, String[]> users = new HashMap<>();
    static {
        users.put("anbu", new String[]{"sir123", "admin"});
        users.put("udhaya", new String[]{"student123", "student"});
        users.put("karthik", new String[]{"pass", "student"});
        // Add more students as needed
    }
    
    public static String getRole(String username, String password) {
        String[] details = users.get(username);
        if (details != null && details[0].equals(password)) {
            return details[1];
        }
        return null;
    }
}