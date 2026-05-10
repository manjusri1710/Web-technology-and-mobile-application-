<%@ page import="java.util.List" %>
<%
    String role = (String) session.getAttribute("role");
    if (!"admin".equals(role)) response.sendError(403);
%>
<!DOCTYPE html>
<html>
<head><title>Replace PPT - Admin</title></head>
<body>
    <h2>Replace or Upload Maths PPT</h2>
    <p style="color:green">${message}</p>
    <p style="color:red">${error}</p>
    <form method="post" action="edit" enctype="multipart/form-data">
        Select PPT file (.ppt or .pptx): <input type="file" name="pptFile" required/>
        <br/><br/>
        <input type="submit" value="Upload & Replace"/>
    </form>
    <br/>
    <a href="dashboard">Back to Dashboard</a>
</body>
</html>