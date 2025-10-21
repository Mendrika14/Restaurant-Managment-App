<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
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
        <a class="active" href="#home">home</a>
        <a href="#dishes">dishes</a>
        <a href="#about">about</a>
        <a href="#menu">menu</a>
        <a href="#review">review</a>
        <a href="#order">order</a>
    </nav>

    <div class="icons">
        <i class="fa fa-bars" id="menu-bars"></i>
        <a href="ListVente" class="fa fa-money"></a>
        <a href="ajoutproduit.jsp" class="fa fa-plus"></a>
        <a href="index.jsp" class="fa fa-sign-out"></a>
    </div>
    <br><br>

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
            for(int i=0;i<ara.size();i++){
        %>
        <div class="box">
            <div class="image">
                <img src="images/<%   out.println(ara.get(i).getId());     %>.jpg" alt="">
                <a href="<%   out.println("DeleteProduct?id="+ara.get(i).getId());     %>" class="fa fa-trash"></a>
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
                <form action="AddMenu" method="GET">
                    <button class="btn">Add menu</button>                
                    <i style="font-size:15px;margin-left: 10px;" class="fa fa-plus" onclick="augmenter(<%   out.println(i);     %>)"></i><input style="width:80px;text-align: center;" type="number" name="qt" value="0" <%   out.println("id=ae"+i);     %>><i class="fa fa-minus" style="font-size:15px;" onclick="diminuer(<%   out.println(i);     %>)"></i>
                    <input type="hidden" name="id" <%   out.println("value="+ara.get(i).getId());     %>>
                </form>
                <br><br>
                <%
                    if(request.getAttribute("boutton")!=null){
                        if((request.getAttribute("id").toString()).compareTo(ara.get(i).getId())==0){
                            out.println("<i style=\"color:red;font-weight:bolder;font-size:15px;\">"+request.getAttribute("boutton")+"</i><br/><br/><br/>");
                        }
                    }
                %>
                <a href=<%   out.println("LoadProduit?id="+ara.get(i).getId());     %> class="bout">Modify</a> <br><br>
            <span class="price">$<%   out.println(ara.get(i).getPrix());     %></span>
            </div>
        </div>
        <%
            }
        %>
    </div>
</section>
<section class="review" id="review">
    <%
        Vector<Achat> vect=(Vector<Achat>)request.getAttribute("date");
        for(int i=1;i<vect.size();i++){ 
            if(vect.get(i)!=vect.get(i-1)){
        %>    
        <a href="<%   out.println(vect.get(i).getDate());     %>"><%   out.println(vect.get(i).getDate());     %></a>
    <% 
            }
        }
    %>    
</section>
</body>
</html>
<script src="js/script.js"></script>