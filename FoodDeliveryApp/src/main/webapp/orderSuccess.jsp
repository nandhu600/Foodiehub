<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%
Double subtotal = (Double)session.getAttribute("subtotal");
Double deliveryFee = (Double)session.getAttribute("deliveryFee");
Double gst = (Double)session.getAttribute("gst");
Double grandTotal = (Double)session.getAttribute("grandTotal");

if(subtotal==null) subtotal=0.0;
if(deliveryFee==null) deliveryFee=40.0;
if(gst==null) gst=10.0;
if(grandTotal==null) grandTotal=0.0;
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>FoodieHub | Order Success</title>

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:'Segoe UI',sans-serif;
}

body{
background:#f5f5f5;
display:flex;
justify-content:center;
align-items:center;
height:100vh;
}

.container{

width:650px;
background:white;
padding:40px;
border-radius:18px;
box-shadow:0 5px 20px rgba(0,0,0,.15);
text-align:center;

}

.icon{

font-size:80px;
margin-bottom:15px;

}

h1{

color:#28a745;
margin-bottom:10px;

}

.message{

font-size:18px;
color:#666;
margin-bottom:30px;

}

.bill{

background:#fafafa;
padding:25px;
border-radius:12px;
text-align:left;

}

.bill h2{

margin-bottom:20px;
color:#333;

}

.row{

display:flex;
justify-content:space-between;
margin:15px 0;
font-size:18px;

}

.total{

border-top:1px solid #ddd;
padding-top:18px;
font-size:22px;
font-weight:bold;
color:#fc8019;

}

.btn{

display:inline-block;
margin-top:30px;
padding:15px 35px;
background:#fc8019;
color:white;
text-decoration:none;
font-size:18px;
border-radius:10px;
transition:.3s;

}

.btn:hover{

background:#e46d00;

}

</style>

</head>

<body>

<div class="container">

<div class="icon">
🎉
</div>

<h1>Order Placed Successfully!</h1>

<div class="message">

Thank you for ordering with <b>FoodieHub</b> 🍔

<br><br>

Your delicious food is being prepared.

</div>

<div class="bill">

<h2>Order Summary</h2>

<div class="row">
<span>Items Total</span>
<span>₹ <%=subtotal%></span>
</div>

<div class="row">
<span>Delivery Fee</span>
<span>₹ <%=deliveryFee%></span>
</div>

<div class="row">
<span>Platform Fee</span>
<span>₹ <%=gst%></span>
</div>

<div class="row total">
<span>Total Paid</span>
<span>₹ <%=grandTotal%></span>
</div>

</div>

<a href="home" class="btn">

🍔 Continue Shopping

</a>

</div>

<%
session.removeAttribute("subtotal");
session.removeAttribute("deliveryFee");
session.removeAttribute("gst");
session.removeAttribute("grandTotal");
%>

</body>

</html>