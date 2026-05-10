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
<meta charset="UTF-8">
<title>Bank Dashboard</title>
<style>
body{
font-family: Arial, sans-serif;
margin:0;
background:#f4f6f9;
}
.header{
background:#1e3c72;
color:white;
padding:15px;
text-align:center;
}
.container{
width:500px;
margin:40px auto;
background:white;
padding:30px;
border-radius:10px;
box-shadow:0 0 15px rgba(0,0,0,0.3);
text-align:center;
}
button{
width:100%;

padding:12px;
margin:10px 0;
background:#2a5298;
color:white;
border:none;
border-radius:5px;
font-size:16px;
cursor:pointer;
font-weight:bold;
}
button:hover{
background:#1e3c72;
}
.logout{
background:#c0392b;
}
.logout:hover{
background:#922b21;
}
.user-info{
margin-bottom:20px;
font-weight:bold;
color:#1e3c72;
}
.balance-card{
background:#eaf1ff;
padding:15px;
border-radius:8px;
margin-bottom:20px;
box-shadow:0 0 5px rgba(0,0,0,0.1);
}

.balance-amount{
font-size:22px;
color:#2a5298;
font-weight:bold;
}
.timer{
font-size:13px;
color:#888;
margin-top:5px;
}
</style>

<script>
window.history.forward();
function noBack() {
window.history.forward();
}

var timeLeft = 300;

function startTimer(){
var timer = setInterval(function(){
timeLeft--;
document.getElementById("timer").innerHTML =
"Session expires in: " + timeLeft + " sec";

if(timeLeft <= 0){
clearInterval(timer);
window.location.href="logout";
}
},1000);

}

function loadBalance(){
fetch("balance")
.then(response => response.text())
.then(data => {
document.getElementById("balanceValue").innerHTML = data;
});
}
</script>

</head>

<body onload="noBack(); startTimer(); loadBalance();">

<div class="header">
<h2>User Dashboard</h2>
</div>

<div class="container">

<div class="user-info">
Welcome, <%= session.getAttribute("name") != null ? session.getAttribute("name") : "User" %>
<br>
<span class="timer" id="timer"></span>
</div>

<div class="balance-card">
Current Balance
<div class="balance-amount" id="balanceValue">
Loading...

</div>
</div>

<form action="balance" method="get">
<button type="submit">Check Balance</button>
</form>

<form action="deposit.jsp" method="get">
<button type="submit">Deposit Money</button>
</form>

<form action="withdraw.jsp" method="get">
<button type="submit">Withdraw Money</button>
</form>

<form action="transactions" method="get">
<button type="submit">View Transactions</button>
</form>

<form action="downloadStatement" method="get">
<button type="submit">Download PDF Statement</button>
</form>

<form action="logout" method="get">
<button type="submit" class="logout">Logout</button>
</form>

</div>

</body>
</html>