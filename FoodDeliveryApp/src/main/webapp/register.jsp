<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FoodieHub | Register</title>

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:'Segoe UI',Arial,sans-serif;
}

body{
background:linear-gradient(135deg,#ff6b35,#ff914d);
height:100vh;
display:flex;
justify-content:center;
align-items:center;
}

.container{
width:400px;
background:#fff;
padding:35px;
border-radius:18px;
box-shadow:0 10px 25px rgba(0,0,0,.25);
}

.logo{
text-align:center;
font-size:32px;
font-weight:bold;
color:#ff6b35;
margin-bottom:10px;
}

h2{
text-align:center;
color:#333;
margin-bottom:25px;
}

.input-box{
margin-bottom:18px;
}

.input-box input{
width:100%;
padding:14px;
border:1px solid #ddd;
border-radius:8px;
font-size:15px;
outline:none;
transition:.3s;
}

.input-box input:focus{
border-color:#ff6b35;
box-shadow:0 0 8px rgba(255,107,53,.3);
}

.btn{
width:100%;
padding:14px;
background:#ff6b35;
color:white;
border:none;
border-radius:8px;
font-size:17px;
font-weight:bold;
cursor:pointer;
transition:.3s;
}

.btn:hover{
background:#e85b27;
}

.login-link{
margin-top:20px;
text-align:center;
font-size:15px;
}

.login-link a{
text-decoration:none;
color:#ff6b35;
font-weight:bold;
}

.login-link a:hover{
text-decoration:underline;
}

</style>

</head>

<body>

<div class="container">

<div class="logo">🍔 FoodieHub</div>

<h2>Create Account</h2>

<form action="register" method="post">

<div class="input-box">
<input
type="text"
name="username"
placeholder="Enter Username"
required>
</div>

<div class="input-box">
<input
type="email"
name="email"
placeholder="Enter Email"
required>
</div>

<div class="input-box">
<input
type="password"
name="password"
placeholder="Enter Password"
required>
</div>

<div class="input-box">
<input
type="text"
name="address"
placeholder="Enter Address"
required>
</div>

<button class="btn" type="submit">
Register
</button>

</form>

<div class="login-link">
Already have an account?
<a href="login.jsp">Login Here</a>
</div>

</div>

</body>
</html>