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
        <i class="fa fa-search" id="search-icon"></i>
        <a href="ajoutproduit.jsp" class="fa fa-plus"></a>
        <a href="index.jsp" class="fa fa-sign-out"></a>
    </div>
    <br><br>
    </header>
    <section class="dishes" id="dishes">
    </section>

    <section class="about" id="about">
        <br><br><br>
    <h2 style="font-size: 25px;margin-left:300px ;">Nos Vente aujourd'hui</h2> <br>
<%
    int somme=0;
    Vector<Achat> ara=(Vector<Achat>)request.getAttribute("produit");
    if(ara!=null && ara.size()!=0){ %>
    <br><br>
    <table id="customers">
        <tr>
            <th>Nom Produit</th>  
            <th>Quantite</th>  
            <th>Prix</th>
            <th>Client</th>
        </tr>
        <%
            for(int i=0;i<ara.size()-1;i++){
        %>
        <tr>
            <td>
                <% 
                    if(ara.get(i).getProduit().compareTo(ara.get(i+1).getProduit())!=0 ){
                        out.println(ara.get(i).getProduit()); 
                    }
                %>
            </td>                
            <td><% 
                    if(ara.get(i).getClient().compareTo(ara.get(i+1).getClient())!=0){
                        out.println(ara.get(i).getClient());                     
                    }
                %>
            </td>
            <td><% out.println(ara.get(i).getQuantite()); %></td>
            <td><% out.println(ara.get(i).getPrix()); %></td>
        </tr>
        <%
            somme=somme+(ara.get(i).getPrix()*ara.get(i).getQuantite());
            }
        %>
        <tr>
            <td></td>                
            <td></td>
            <td>Chiffre d'affaire : <% out.println(somme); %> $ </td>
        </tr>
    </table>
        <%
            }
        else{
            out.println("<br/><br/><br/><br/><h1 style=\"text-align:center;\">AUCUNE ACHAT!</h1><br/><br/><br/><br/>");            
        }
    %>
    <br><br><br>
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
    </body>
</html>
