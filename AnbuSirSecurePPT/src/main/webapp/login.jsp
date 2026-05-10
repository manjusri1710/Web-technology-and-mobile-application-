<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>Anbu Sir PPT Login</title></head>
<body>
    <h2>Login to Access PPT Server</h2>
    <p style="color:red">${error}</p>
    <form method="post" action="login">
        Username: <input type="text" name="username"/><br/><br/>
        Password: <input type="password" name="password"/><br/><br/>
        <input type="submit" value="Login"/>
    </form>
    <hr/>
    <p>Demo: anbu / sir123 (admin) | udhaya / student123 (student)</p>
</body>
</html>