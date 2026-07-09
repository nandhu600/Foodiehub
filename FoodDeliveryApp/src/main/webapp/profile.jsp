<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>

<style>

body{
background:#f5f5f5;
font-family:Arial,sans-serif;
}

.profile-container{
width:450px;
margin:60px auto;
background:white;
padding:30px;
border-radius:15px;
box-shadow:0 4px 15px rgba(0,0,0,.15);
text-align:center;
}

.profile-icon{
font-size:80px;
margin-bottom:15px;
}

h1{
color:#fc8019;
margin-bottom:20px;
}

.info{
font-size:18px;
margin:15px 0;
}

.btn{
display:block;
width:100%;
padding:12px;
margin-top:12px;
background:#fc8019;
color:white;
text-decoration:none;
border-radius:8px;
font-weight:bold;
}

.btn:hover{
background:#e46f00;
}

.logout{
background:#e53935;
}

.logout:hover{
background:#c62828;
}

</style>
</head>
<body>

<jsp:include page="navbar.jsp"/>

<div class="profile-container">

<div class="profile-icon">👤</div>

<h1>User Profile</h1>

<div class="info">
👤 Name :
<%= session.getAttribute("username") %>
</div>

<div class="info">
📧 Email :
<%= session.getAttribute("email") %>
</div>

<div class="info">
👑 Role :
<%= session.getAttribute("role") %>
</div>
<a href="orders" class="btn">
📦 My Orders
</a>

<a href="cart" class="btn">
🛒 My Cart
</a>

<a href="logout" class="btn logout">
🚪 Logout
</a>

</div>

</body>
</html>