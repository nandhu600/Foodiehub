

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:'Poppins',sans-serif;
}

.navbar{

height:75px;

background:#ffffff;

display:flex;

justify-content:space-between;

align-items:center;

padding:0 60px;

box-shadow:0 4px 15px rgba(0,0,0,.08);

position:relative;

top:0;

z-index:999;

}

.logo{

font-size:30px;

font-weight:700;

color:#fc8019;

text-decoration:none;

display:flex;

align-items:center;

gap:12px;

}

.logo i{

font-size:34px;

}

.nav-links{

display:flex;

align-items:center;

gap:18px;

}

.nav-links a{

text-decoration:none;

color:#444;

font-size:16px;

font-weight:600;

padding:12px 20px;

border-radius:30px;

transition:.3s;

}

.nav-links a i{

margin-right:8px;

}

.nav-links a:hover{

background:#fc8019;

color:white;

}

.logout{

background:#fc8019;

color:white !important;

}

.logout:hover{

background:#e56d00 !important;

transform:scale(1.05);

}

</style>

<nav class="navbar">

<a href="home" class="logo">

<i class="fa-solid fa-burger"></i>

FoodieHub

</a>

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

<a href="profile.jsp">

<i class="fa-solid fa-user"></i>

Profile

</a>

<a href="logout" class="logout">

<i class="fa-solid fa-right-from-bracket"></i>

Logout

</a>

</div>

</nav>