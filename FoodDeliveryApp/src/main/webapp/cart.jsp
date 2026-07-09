<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.tap.model.CartItem"%>

<%
List<CartItem> cart=(List<CartItem>)request.getAttribute("cartItems");
Double grandTotal=(Double)request.getAttribute("grandTotal");

if(grandTotal==null){
    grandTotal=0.0;
}
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>FoodieHub | Cart</title>

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:'Segoe UI',sans-serif;
}

body{
background:#f5f5f5;
}

.header{
background:#fc8019;
color:white;
padding:18px;
text-align:center;
font-size:30px;
font-weight:bold;
}

.container{
width:90%;
margin:30px auto;
display:flex;
gap:30px;
align-items:flex-start;
}

.left{
flex:3;
}

.right{
flex:1;
}

.card{
display:flex;
justify-content:space-between;
align-items:center;
background:white;
padding:20px;
margin-bottom:20px;
border-radius:15px;
box-shadow:0 4px 12px rgba(0,0,0,.12);
}

.item{
display:flex;
gap:20px;
align-items:center;
}

.item img{
width:150px;
height:110px;
object-fit:cover;
border-radius:10px;
}

.name{
font-size:22px;
font-weight:bold;
margin-bottom:10px;
}

.price{
font-size:20px;
color:green;
font-weight:bold;
margin-bottom:8px;
}

.qty{
display:flex;
align-items:center;
gap:15px;
margin-top:10px;
}

.qty a{
width:35px;
height:35px;
background:#fc8019;
color:white;
text-decoration:none;
display:flex;
justify-content:center;
align-items:center;
border-radius:50%;
font-size:22px;
}

.qty span{
font-size:20px;
font-weight:bold;
}

.remove{
display:inline-block;
margin-top:15px;
padding:10px 18px;
background:red;
color:white;
text-decoration:none;
border-radius:8px;
}

.summary{
background:white;
padding:25px;
border-radius:15px;
box-shadow:0 4px 12px rgba(0,0,0,.12);
position:sticky;
top:20px;
}

.summary h2{
margin-bottom:20px;
}

.row{
display:flex;
justify-content:space-between;
margin:15px 0;
font-size:18px;
}

.total{
font-size:24px;
font-weight:bold;
color:green;
border-top:1px solid #ddd;
padding-top:15px;
}

.checkout{
width:100%;
padding:15px;
margin-top:20px;
border:none;
background:#fc8019;
color:white;
font-size:18px;
font-weight:bold;
border-radius:10px;
cursor:pointer;
}

.checkout:hover{
background:#e56f00;
}

.empty{
text-align:center;
margin-top:80px;
font-size:30px;
color:gray;
}

</style>

</head>

<body>

<jsp:include page="navbar.jsp"/>

<div class="header">
🛒 My Cart
</div>

<%
if(cart!=null && !cart.isEmpty()){
%>

<div class="container">

<div class="left">

<%
for(CartItem c:cart){
%>

<div class="card">

<div class="item">

<img src="<%=c.getImage()%>" alt="<%=c.getName()%>">

<div>

<div class="name">
<%=c.getName()%>
</div>

<div class="price">
₹ <%=c.getPrice()%>
</div>

<div>
Item Total :
₹ <%=c.getTotal()%>
</div>

<div class="qty">

<a href="updateCart?id=<%=c.getCartId()%>&action=dec">-</a>

<span>
<%=c.getQuantity()%>
</span>

<a href="updateCart?id=<%=c.getCartId()%>&action=inc">+</a>

</div>

<a class="remove"
href="removeCart?id=<%=c.getCartId()%>">
Remove
</a>

</div>

</div>

</div>

<%
}
%>

</div>

<div class="right">

<div class="summary">

<h2>Bill Details</h2>

<div class="row">
<span>Items Total</span>
<span>₹ <%=grandTotal%></span>
</div>

<div class="row">
<span>Delivery Fee</span>
<span>₹40</span>
</div>

<div class="row">
<span>Platform Fee</span>
<span>₹10</span>
</div>

<div class="row">
<span>Discount</span>
<span style="color:green;">-₹30</span>
</div>

<div class="row total">
<span>Total</span>
<span>₹ <%=grandTotal+20%></span>
</div>

<form action="checkout" method="get">

<button class="checkout">

Proceed To Checkout

</button>

</form>

</div>

</div>

</div>

<%
}else{
%>

<div class="empty">

🛒 Cart is Empty

</div>

<%
}
%>

</body>
</html>