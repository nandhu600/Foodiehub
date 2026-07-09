<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.Menu" %>

<!DOCTYPE html>
<html>
<head>

<title>FoodieHub | Menu</title>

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


/* NAVBAR */

.navbar{

    height:90px;
    background:white;
    display:flex;
    align-items:center;
    justify-content:space-between;
    padding:0 70px;
    box-shadow:0 2px 10px #ddd;
}


.logo{

    font-size:32px;
    font-weight:bold;
    color:#ff7a00;

}


.logo i{

    margin-right:10px;

}


.nav-links{

    display:flex;
    gap:40px;
    align-items:center;

}


.nav-links a{

    text-decoration:none;
    color:#333;
    font-size:20px;
    font-weight:bold;

}


.nav-links i{

    margin-right:8px;

}


.logout{

    background:#ff7a00;
    color:white !important;
    padding:15px 25px;
    border-radius:30px;

}


/* TITLE */

.menu-header{

    background:#ff7a00;
    color:white;
    text-align:center;
    padding:25px;
    font-size:32px;
    font-weight:bold;

}



/* MENU CONTAINER */

.menu-container{

    width:85%;
    margin:25px auto;

}



/* CARD */


.menu-card{

    background:white;
    height:260px;
    border-radius:20px;
    margin-bottom:25px;

    display:flex;
    justify-content:space-between;
    align-items:center;

    padding:25px;

    box-shadow:0 5px 15px rgba(0,0,0,0.12);

}



.menu-details{

    width:65%;

}



.menu-details h2{

    font-size:28px;
    margin-bottom:12px;

}


.category{

    font-size:18px;
    color:#777;
    margin-bottom:15px;

}



.price{

    font-size:24px;
    font-weight:bold;
    color:#0b8f2c;
    margin-bottom:15px;

}


.description{

    font-size:18px;
    color:#555;

}




.right-section{

    width:220px;
    text-align:center;

}


.food-img{

    width:210px;
    height:150px;

    object-fit:cover;

    border-radius:15px;

}



.add-btn{

    margin-top:15px;

    background:#ff7a00;
    color:white;

    border:none;

    padding:14px 35px;

    border-radius:8px;

    font-size:18px;

    font-weight:bold;

    cursor:pointer;

}


.add-btn:hover{

    background:#e56700;

}



</style>

</head>



<body>


<!-- NAVBAR -->

<div class="navbar">


<div class="logo">

<i class="fa-solid fa-burger"></i>
FoodieHub

</div>



<div class="nav-links">


<a href="home.jsp">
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


<a href="profile.jsp">
<i class="fa-solid fa-user"></i>
Profile
</a>


<a class="logout" href="logout">
<i class="fa-solid fa-right-from-bracket"></i>
Logout
</a>



</div>


</div>



<!-- HEADER -->


<div class="menu-header">

🍽 Restaurant Menu

</div>



<div class="menu-container">


<%

List<Menu> menus=(List<Menu>)request.getAttribute("menus");


if(menus!=null && !menus.isEmpty()){


for(Menu m:menus){


%>



<div class="menu-card">


<div class="menu-details">


<h2>
<%=m.getItemName()%>
</h2>



<div class="category">

Category : <%=m.getCategory()%>

</div>



<div class="price">

₹ <%=m.getPrice()%>

</div>



<div class="description">

<%=m.getDescription()%>

</div>



</div>



<div class="right-section">


<img class="food-img"

src="<%=m.getImage()%>"

onerror="this.onerror=null;this.src='https://via.placeholder.com/210x150?text=Food';">


<form action="addToCart" method="post">


<input type="hidden"
name="menuId"
value="<%=m.getMenuId()%>">


<button class="add-btn">

ADD +

</button>


</form>



</div>



</div>




<%


}

}

else{


%>


<h2 style="text-align:center">

No Menu Available

</h2>


<%


}

%>


</div>


</body>


</html>