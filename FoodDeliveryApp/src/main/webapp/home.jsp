<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.tap.model.Restaurant"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FoodieHub | Home</title>

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:Arial,sans-serif;
}

body{
background:#f5f5f5;
}

/* Navbar */

.navbar{
background:#222;
padding:15px 60px;
display:flex;
justify-content:space-between;
align-items:center;
}

.logo{
font-size:28px;
font-weight:bold;
color:white;
}

.nav-links a{
text-decoration:none;
color:white;
margin-left:25px;
font-size:17px;
transition:.3s;
}

.nav-links a:hover{
color:#ff914d;
}

/* Hero */

.hero{
background:linear-gradient(to right,#ff6b35,#ff914d);
color:white;
text-align:center;
padding:60px;
}

.hero h1{
font-size:42px;
margin-bottom:10px;
}

.hero p{
font-size:18px;
}

/* Search */

.search-box{
display:flex;
justify-content:center;
margin:30px;
}

.search-box form{
width:60%;
display:flex;
}

.search-box input{
flex:1;
padding:15px;
font-size:16px;
border:1px solid #ddd;
border-radius:8px 0 0 8px;
outline:none;
}

.search-box button{
padding:15px 30px;
border:none;
background:#ff6b35;
color:white;
cursor:pointer;
border-radius:0 8px 8px 0;
}

.search-box button:hover{
background:#e65a28;
}

/* Restaurant */

.restaurant-container{
width:90%;
margin:auto;
display:grid;
grid-template-columns:repeat(auto-fit,minmax(300px,1fr));
gap:25px;
padding-bottom:40px;
}

.restaurant-card{
background:white;
border-radius:15px;
overflow:hidden;
box-shadow:0 5px 15px rgba(0,0,0,.15);
transition:.3s;
}

.restaurant-card:hover{
transform:translateY(-6px);
}

.restaurant-card img{
width:100%;
height:220px;
object-fit:cover;
}

.card-body{
padding:20px;
}

.card-body h2{
margin-bottom:10px;
}

.card-body p{
margin:8px 0;
color:#555;
}

.view-btn{
display:block;
text-decoration:none;
margin-top:15px;
}

.view-btn button{
width:100%;
padding:12px;
background:#ff6b35;
color:white;
border:none;
border-radius:8px;
cursor:pointer;
font-size:16px;
}

.view-btn button:hover{
background:#e65a28;
}

/* Footer */

.footer{
background:#222;
color:white;
text-align:center;
padding:20px;
margin-top:30px;
}

</style>

</head>

<body>

<%@ include file="navbar.jsp"%>

<div class="hero">

<h1>Welcome to FoodieHub 🍔</h1>

<p>Order Delicious Food Anytime, Anywhere</p>

</div>

<div class="search-box">

<form action="home" method="get">

<input
type="text"
name="search"
placeholder="Search Restaurants or Cuisine">

<button type="submit">
Search
</button>

</form>

</div>

<div class="restaurant-container">

<%

List<Restaurant> restaurants =
(List<Restaurant>)request.getAttribute("restaurants");

if(restaurants!=null && !restaurants.isEmpty()){

for(Restaurant r : restaurants){

%>

<div class="restaurant-card">

<img src="<%=r.getImage()%>" alt="Restaurant">

<div class="card-body">

<h2><%=r.getName()%></h2>

<p><b>Cuisine :</b> <%=r.getCuisineType()%></p>

<p>⭐ <%=r.getRating()%></p>

<p>⏱ <%=r.getDeliveryTime()%> mins</p>

<p>📍 <%=r.getAddress()%></p>

<a class="view-btn"
href="menu?restaurantId=<%=r.getRestaurantId()%>">

<button>

View Menu

</button>

</a>

</div>

</div>

<%

}

}else{

%>

<h2 style="width:100%;text-align:center;color:red;">
No Restaurants Found
</h2>

<%

}

%>

</div>

<div class="footer">

<h3>FoodieHub</h3>

<p>Fresh Food • Fast Delivery • Great Taste</p>

<p>© 2026 FoodieHub</p>

</div>

</body>
</html>