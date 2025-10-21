<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page session="true" %>
<%@ page import = "javax.servlet.http.*,java.util.*" %>
<%@ page import="model.*,metier.*,controller.*" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Complete Responsive Food Website Design Tutorial</title>

    <link rel="stylesheet" href="css/swiper.min.css" />

    <!-- font awesome cdn link  -->
<link rel="stylesheet" href="css/font-awesome.min.css">

    <!-- custom css file link  -->
    <link rel="stylesheet" href="css/style.css">

</head>
<body>
    
<!-- header section starts      -->

<header>

    <a href="#" class="logo"><i class="fa fa-utensils"></i>resto.</a>

    <nav class="navbar">
        <a class="active" href="Login">home</a>
        <a href="#dishes">dishes</a>
        <a href="#about">about</a>
        <a href="#menu">menu</a>
        <a href="#review">review</a>
        <a href="#order">order</a>
    </nav>

    <div class="icons">
        <i class="fa fa-bars" id="menu-bars"></i>
        <i class="fa fa-search"  onclick="shooo()" id="search-icon"></i>
        <a href="LoadFact" class="fa fa-heart"></a>
        <a href="index.jsp" class="fa fa-sign-out"></a>
    </div>
    <br><br>
    <form action="Search" method="POST" id="togglesearch">
        <input type="search" name="search" placeholder=""/>
        <input type="submit" value="Search"/>
    </form>

</header>
<section class="dishes" id="dishes">
</section>

<section class="about" id="about">
</section>
<section class="menu" id="menu">

    <h3 class="sub-heading"> our menu </h3>
    <h1 class="heading"> today's speciality </h1>

    <div class="box-container">
        <%
            Vector<Produit> ara=(Vector<Produit>)request.getAttribute("produit");
            if(ara!=null){
            for(int i=0;i<ara.size();i++){
        %>
        <div class="box">
            <div class="image">
                <img src="images/<%   out.println(ara.get(i).getId());     %>.jpg" alt="">
                <a href="" class="fa fa-heart"></a>
            </div>
            <div class="content">
                <div class="stars">
                    <i class="fa fa-star"></i>
                    <i class="fa fa-star"></i>
                    <i class="fa fa-star"></i>
                    <i class="fa fa-star"></i>
                    <i class="fa fa-star-half-alt"></i>
                </div>
                <h3><%   out.println(ara.get(i).getNom());     %></h3>
                <p><%   out.println(ara.get(i).getDescription());     %></p>
                <br/>
                <form action="AchatProduit" method="POST">
                    <input type="hidden" name="id" <%   out.println("value="+ara.get(i).getId());     %>>
                    <i style="font-size:15px;margin-left: 10px;" class="fa fa-plus" onclick="augmenter(<%   out.println(i);     %>)"></i><input style="width:80px;text-align: center;" type="number" name="qt" value="0" <%   out.println("id=ae"+i);     %>><i class="fa fa-minus" style="font-size:15px;" onclick="diminuer(<%   out.println(i);     %>)"></i>
                    <button style="margin-left:40px;" class="btn">add to cart</button>                
                </form>        
                <br>      
                <span class="price">$<%   out.println(ara.get(i).getPrix());     %></span> <br>
                <br><h1>Tag : <a href="#">#<% out.println(ara.get(i).getTag().replaceAll(",", " #")); %></a></h1>
            </div>
        </div>
        <%
            }
        }
        else{
            out.println("<br/><br/><br/><br/><h1 style=\"text-align:center;\">AUCUN COMMANDE!</h1><br/><br/><br/><br/>");
        }
        %>
    </div>
</section>
<section class="footer">

    <div class="box-container">

        <div class="box">
            <h3>locations</h3>
            <a href="#">india</a>
            <a href="#">japan</a>
            <a href="#">russia</a>
            <a href="#">USA</a>
            <a href="#">france</a>
        </div>

        <div class="box">
            <h3>quick links</h3>
            <a href="#">home</a>
            <a href="#">dishes</a>
            <a href="#">about</a>
            <a href="#">menu</a>
            <a href="#">reivew</a>
            <a href="#">order</a>
        </div>

        <div class="box">
            <h3>contact info</h3>
            <a href="#">+123-456-7890</a>
            <a href="#">+111-222-3333</a>
            <a href="#">shaikhanas@gmail.com</a>
            <a href="#">anasbhai@gmail.com</a>
            <a href="#">mumbai, india - 400104</a>
        </div>

        <div class="box">
            <h3>follow us</h3>
            <a href="#">facebook</a>
            <a href="#">twitter</a>
            <a href="#">instagram</a>
            <a href="#">linkedin</a>
        </div>

    </div>

    <div class="credit"> copyright @ 2021 by <span>mr. web designer</span> </div>

</section>

<!-- footer section ends -->

<!-- loader part  -->
<div class="loader-container">
    <img src="images/loader.gif" alt="">
</div>





















<script src="js/swiper-bundle.min.js"></script>

<!-- custom js file link  -->
<script src="js/script.js"></script>

</body>
</html>