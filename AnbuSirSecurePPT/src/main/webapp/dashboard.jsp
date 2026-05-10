<%@ page import="java.util.List" %>
<%
    String user = (String) session.getAttribute("user");
    String role = (String) session.getAttribute("role");
    if (user == null) response.sendRedirect("login");
%>
<!DOCTYPE html>
<html>
<head><title>PPT Dashboard</title></head>
<body>
    <h2>Welcome, <%= user %> (Role: <%= role %>)</h2>
    <h3>Available PPT Files</h3>
    <ul>
    <% for (String file : (List<String>) request.getAttribute("pptFiles")) { %>
        <li>
            <a href="view?file=<%= file %>">View <%= file %></a>
            <% if ("admin".equals(role)) { %>
                <span style="color:red"> [Admin only: to replace, use Edit page]</span>
            <% } %>
        </li>
    <% } %>
    </ul>
    <% if ("admin".equals(role)) { %>
        <a href="edit">Edit/Upload PPT (Admin only)</a><br/>
    <% } %>
    <a href="logout">Logout</a>
</body>
</html>