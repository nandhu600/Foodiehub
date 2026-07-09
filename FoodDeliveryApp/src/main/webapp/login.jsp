<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>FoodieHub | Login</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600;700&display=swap" rel="stylesheet">

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:'Poppins',sans-serif;
}

body{

height:100vh;

display:flex;
justify-content:center;
align-items:center;

background:url("https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=1600") no-repeat center center/cover;

overflow:hidden;

}

body::before{

content:"";

position:absolute;

top:0;
left:0;

width:100%;
height:100%;

background:rgba(0,0,0,.55);

}

.container{

position:relative;

z-index:10;

width:90%;
max-width:1200px;

display:flex;
justify-content:space-between;
align-items:center;

}

/* Left Side */

.left{

width:50%;

color:white;

padding-right:60px;

}

.left h1{

font-size:60px;

font-weight:700;

margin-bottom:20px;

line-height:1.2;

}

.left p{

font-size:22px;

line-height:38px;

color:#f3f3f3;

margin-bottom:25px;

}

.quote{

font-size:20px;

font-style:italic;

color:#ffd166;

line-height:35px;

}

/* Right Side */

.login-box{

width:420px;

background:rgba(255,255,255,.15);

backdrop-filter:blur(15px);

padding:40px;

border-radius:25px;

box-shadow:0 10px 30px rgba(0,0,0,.35);

border:1px solid rgba(255,255,255,.2);

}

.login-box h2{

text-align:center;

color:white;

font-size:34px;

margin-bottom:10px;

}

.login-box p{

text-align:center;

color:#eee;

margin-bottom:30px;

}

.input-box{

width:100%;

padding:15px 18px;

margin-bottom:18px;

border:none;

outline:none;

border-radius:12px;

font-size:15px;

background:rgba(255,255,255,.9);

}

.input-box:focus{

box-shadow:0 0 10px #fc8019;

}

.btn{

width:100%;

padding:15px;

background:#fc8019;

color:white;

border:none;

border-radius:12px;

font-size:18px;

font-weight:bold;

cursor:pointer;

transition:.3s;

}

.btn:hover{

background:#e46f00;

transform:translateY(-2px);

}

.error{

background:#ffebee;

color:red;

padding:10px;

border-radius:8px;

margin-bottom:15px;

text-align:center;

}

.register{

text-align:center;

margin-top:25px;

color:white;

}

.register a{

color:#ffd166;

text-decoration:none;

font-weight:bold;

}

.register a:hover{

text-decoration:underline;

}

.logo{

text-align:center;

font-size:38px;

margin-bottom:10px;

}

/* Responsive */

@media(max-width:900px){

.container{

flex-direction:column;

}

.left{

width:100%;

text-align:center;

padding:0;

margin-bottom:40px;

}

.left h1{

font-size:42px;

}

.left p{

font-size:18px;

line-height:30px;

}

.login-box{

width:100%;

max-width:420px;

}

}

</style>

</head>

<body>

<div class="container">

<div class="left">

<h1>🍔 FoodieHub</h1>

<p>

Fresh Food.<br>

Fast Delivery.<br>

Happiness at your Doorstep.

</p>

<div class="quote">

❝ Great food is the ingredient that binds us together. ❞

<br><br>

🍕 Pizza, 🍔 Burgers, 🍜 Noodles, 🍰 Desserts

<br>

Delivered Hot & Fresh in Minutes!

</div>

</div>

<div class="login-box">

<div class="logo">🍽️</div>

<h2>Welcome Back</h2>

<p>Sign in to continue your delicious journey</p>

<%
if(request.getParameter("error")!=null){
%>

<div class="error">

Invalid Email or Password

</div>

<%
}
%>

<form action="login" method="post">

<input
type="email"
name="email"
placeholder="Email Address"
class="input-box"
required>

<input
type="password"
name="password"
placeholder="Password"
class="input-box"
required>

<button class="btn" type="submit">

Login

</button>

</form>

<div class="register">

Don't have an account?

<a href="register.jsp">

Create Account

</a>

</div>

</div>

</div>

</body>
</html>