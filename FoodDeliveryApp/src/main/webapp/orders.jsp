<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.OrderTable" %>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>My Orders - FoodieHub</title>

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, sans-serif;
}


body{
    background:#f5f5f5;
}


/* Navbar */

.navbar{

    background:#ff5200;
    color:white;
    padding:15px 40px;

    display:flex;
    justify-content:space-between;
    align-items:center;

}


.logo{

    font-size:26px;
    font-weight:bold;

}


.nav-links a{

    color:white;
    text-decoration:none;
    margin-left:25px;
    font-size:16px;

}


.nav-links a:hover{

    text-decoration:underline;

}



/* Main */

.container{

    width:90%;
    margin:40px auto;

}


.heading{

    font-size:28px;
    margin-bottom:25px;

}



/* Order Card */

.order-card{

    background:white;
    padding:25px;
    margin-bottom:20px;

    border-radius:12px;

    box-shadow:0 3px 10px rgba(0,0,0,0.1);

}


.order-header{

    display:flex;
    justify-content:space-between;

    border-bottom:1px solid #ddd;

    padding-bottom:15px;
    margin-bottom:15px;

}


.order-id{

    font-size:20px;
    font-weight:bold;

}


.status{

    color:green;
    font-weight:bold;

}


.item{

    display:flex;
    justify-content:space-between;

    padding:10px 0;

}


.total{

    margin-top:15px;

    font-size:20px;
    font-weight:bold;

    color:#ff5200;

}


/* Empty */

.empty{

    background:white;

    padding:40px;

    text-align:center;

    border-radius:10px;

    font-size:20px;

}


</style>

</head>


<body>


<!-- Navbar -->

<div class="navbar">


<div class="logo">
<i class="fa-solid fa-utensils"></i>
FoodieHub
</div>


<div class="nav-links">

<a href="home">
<i class="fa-solid fa-house"></i>
Home
</a>




<a href="cart">
<i class="fa-solid fa-cart-shopping"></i>
Cart
</a>


<a href="orders">
<i class="fa-solid fa-bag-shopping"></i>
Orders
</a>


</div>


</div>




<div class="container">


<h1 class="heading">
<i class="fa-solid fa-clock-rotate-left"></i>
My Orders
</h1>



<%

List<OrderTable> orders = (List<OrderTable>)request.getAttribute("orders");


if(orders != null && !orders.isEmpty()){


	for(OrderTable order : orders){

%>



<div class="order-card">


<div class="order-header">


<div class="order-id">

Order ID :
<%=order.getOrderId()%>

</div>


<div class="status">

Delivered

</div>


</div>



<div class="item">

<span>
Order Details
</span>

<span>
Food Order
</span>

</div>



<div class="item">

<span>
Order Date
</span>

<span>
<%=order.getOrderDate()%>
</span>

</div>



<div class="item">

<span>
Payment Status
</span>

<span>
Paid
</span>

</div>



<div class="total">

Total Amount :
₹ <%=order.getTotalAmount()%>

</div>



</div>



<%

}

}

else{

%>


<div class="empty">

<i class="fa-solid fa-box-open"
style="font-size:50px;color:#ff5200;">
</i>

<br><br>

<h2>No Orders Yet</h2>

<p>
You haven't placed any orders yet.
</p>

<br>

<a href="menu"
style="
background:#ff5200;
color:white;
padding:12px 25px;
border-radius:8px;
text-decoration:none;
">

Order Now

</a>


</div>


<%

}

%>



</div>


</body>

</html>