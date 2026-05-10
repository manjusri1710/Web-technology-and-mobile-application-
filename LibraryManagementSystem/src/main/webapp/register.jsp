<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Library Registration</title>

<style>
    body { font-family: Arial, sans-serif; margin: 50px; line-height: 1.6; }
    .form-container { width: 400px; padding: 20px; border: 1px solid #ccc; border-radius: 10px; }
    input, textarea { width: 95%; padding: 8px; margin-bottom: 10px; }
    input[type="submit"] { background-color: #28a745; color: white; border: none; cursor: pointer; }
    input[type="submit"]:hover { background-color: #218838; }
</style>

<script>
function validateForm() {
    // Fetching form values
    let fname = document.forms["regForm"]["fname"].value;
    let lname = document.forms["regForm"]["lname"].value;
    let email = document.forms["regForm"]["email"].value;
    let password = document.forms["regForm"]["password"].value;
    let mobile = document.forms["regForm"]["mobile"].value;
    let address = document.forms["regForm"]["address"].value;

    // Patterns for validation
    let emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;
    let namePattern = /^[A-Za-z\s]+$/;

    // Validation Logic
    if (!namePattern.test(fname) || fname.length < 6) {
        alert("First Name must contain only alphabets and be at least 6 characters long.");
        return false;
    }

    if (lname.trim() == "") {
        alert("Last Name cannot be empty.");
        return false;
    }

    if (password.length < 6) {
        alert("Password must be at least 6 characters.");
        return false;
    }

    if (!email.match(emailPattern)) {
        alert("Please enter a valid Email ID.");
        return false;
    }

    if (mobile.length != 10 || isNaN(mobile)) {
        alert("Mobile number must be exactly 10 digits.");
        return false;
    }

    if (address.trim() == "") {
        alert("Address cannot be empty.");
        return false;
    }

    return true; // Form submits to RegisterServlet only if all checks pass
}
</script>
</head>
<body>

<div class="form-container">
    <h2>LMS Registration</h2>
    <hr>
    <form name="regForm" action="RegisterServlet" method="post" onsubmit="return validateForm()">
        <label>First Name:</label>
        <input type="text" name="fname">
       
        <label>Last Name:</label>
        <input type="text" name="lname">
       
        <label>Email:</label>
        <input type="text" name="email">
       
        <label>Password:</label>
        <input type="password" name="password">
       
        <label>Mobile Number:</label>
        <input type="text" name="mobile">
       
        <label>Address:</label>
        <textarea name="address" rows="3"></textarea>
       
        <input type="submit" value="Register User">
    </form>
</div>

</body>
</html>
