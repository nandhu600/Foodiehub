<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.tap.model.CartItem"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>FoodieHub | Checkout</title>

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:Segoe UI,Arial,sans-serif;
}

body{
background:#f5f5f5;
}

.container{
width:90%;
margin:30px auto;
display:flex;
justify-content:space-between;
gap:30px;
}

.left{
width:65%;
}

.right{
width:35%;
}

.card{
background:white;
padding:25px;
margin-bottom:20px;
border-radius:15px;
box-shadow:0 4px 15px rgba(0,0,0,.12);
}

.card h2{
margin-bottom:20px;
color:#333;
}

input,
textarea,
select{

width:100%;

padding:12px;

margin-top:10px;
margin-bottom:20px;

border:1px solid #ccc;

border-radius:8px;

font-size:16px;

}

textarea{
resize:none;
height:100px;
}

.summary-row{

display:flex;

justify-content:space-between;

margin:12px 0;

font-size:17px;

}

.final{

border-top:1px solid #ddd;

padding-top:15px;

font-size:22px;

font-weight:bold;

color:green;

}

.place-btn{

width:100%;

padding:16px;

margin-top:25px;

background:#fc8019;

color:white;

border:none;

border-radius:10px;

font-size:18px;

cursor:pointer;

font-weight:bold;

}

.place-btn:hover{

background:#e76d00;

}

.item{

display:flex;

justify-content:space-between;

margin:10px 0;

}

</style>

</head>

<body>

<%@ include file="navbar.jsp"%>

<%

List<CartItem> cartItems =
(List<CartItem>)request.getAttribute("cartItems");

Double grandTotal =
(Double)request.getAttribute("grandTotal");

if(grandTotal==null){
grandTotal=0.0;

}

%>

<form action="placeOrder" method="post">

<div class="container">

<div class="left">

<div class="card">

<h2>Delivery Address</h2>

<input
type="text"
name="customerName"
placeholder="Enter your Full name"
required>

<input
type="text"
name="phone"
placeholder="Mobile Number"
required>

<textarea
name="address"
placeholder="Enter Delivery Address"
required></textarea>

</div>

<div class="card">

<h2>Payment Method</h2>

<select name="paymentMode">

<option value="COD">

Cash On Delivery

</option>

<option value="UPI">

UPI

</option>

<option value="CARD">

Credit / Debit Card

</option>

</select>

</div>

</div>

<div class="right">

<div class="card">


<h2>Order Summary</h2>

<%
if(cartItems != null && cartItems.size() > 0){

    for(CartItem item : cartItems){

%>

<div class="item">

    <span>
        <%=item.getName()%>
        x
        <%=item.getQuantity()%>
    </span>

    <span>
        ₹ <%=item.getPrice() * item.getQuantity()%>
    </span>

</div>

<%

    }

}
else{

%>

<div style="color:red;font-size:20px;">
    No items found in cart
</div>

<%

}
%>
<hr>

<div class="summary-row">

<span>Items Total</span>

<span>

₹ <%=grandTotal%>

</span>

</div>

<div class="summary-row">

<span>Delivery Fee</span>

<span>

₹40

</span>

</div>

<div class="summary-row">

<span>Platform Fee</span>

<span>

₹10

</span>

</div>

<div class="summary-row">

<span>Discount</span>

<span style="color:green;">

-₹30

</span>

</div>

<div class="summary-row final">

<span>Total Payable</span>

<span>

₹ <%=grandTotal+20%>

</span>

</div>

<button
type="submit"
class="place-btn">

Place Order

</button>

</div>

</div>

</div>

</form>

</body>

</html>