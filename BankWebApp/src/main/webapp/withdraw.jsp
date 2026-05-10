<%@ page session="true" %>
<%
if(session.getAttribute("user_id") == null){
response.sendRedirect("bank.html");
return;
}
%>

<!DOCTYPE html>
<html>
<head>
<title>Withdraw Money</title>
<style>
body{
font-family: Arial, sans-serif;
background:#f4f6f9;
}
.container{
width:400px;
margin:100px auto;
background:white;
padding:30px;
border-radius:10px;
box-shadow:0 0 10px rgba(0,0,0,0.2);
text-align:center;
}
input{

width:100%;
padding:10px;
margin:10px 0;
}
button{
width:100%;
padding:12px;
background:#2a5298;
color:white;
border:none;
border-radius:5px;
cursor:pointer;
}
button:hover{
background:#1e3c72;
}
.error{
color:red;
font-size:14px;
}
.success{
color:green;
}
</style>

<script>
function validateAndSubmit() {

let amount = document.getElementById("amount").value;

if (amount === "" || isNaN(amount)) {

showMessage("Invalid Amount", true);
return false;
}

amount = parseFloat(amount);

if (amount <= 0) {
showMessage("Amount must be greater than 0", true);
return false;
}

fetch("withdraw", {
method: "POST",
headers: {
"Content-Type": "application/x-www-form-urlencoded"
},
body: "amount=" + amount
})
.then(response => response.text())
.then(data => {

if(data.startsWith("SUCCESS")){
showMessage(data, false);
setTimeout(() => {
window.location.href = "dashboard.jsp";
}, 2000);
} else {
showMessage(data.replace("ERROR:",""), true);
}
});

return false;
}

function showMessage(msg, isError){
let box = document.getElementById("msg");
box.innerHTML = msg;
box.className = isError ? "error" : "success";
}
</script>

</head>
<body>

<div class="container">
<h2>Withdraw Money</h2>

<form onsubmit="return validateAndSubmit();">
<input type="number" id="amount" step="0.01" min="1" placeholder="Enter Amount" required>
<button type="submit">Withdraw</button>
</form>

<div id="msg"></div>

<br>
<a href="dashboard.jsp">Back to Dashboard</a>

</div>

</body>
</html>