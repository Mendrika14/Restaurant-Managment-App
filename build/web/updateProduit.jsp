<%-- 
    Document   : updateProduit
    Created on : 1 mai 2022, 21:18:33
    Author     : MON PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page session="true" %>
<%@ page import = "javax.servlet.http.*,javax.servlet.*" %>

<%@ page import="model.*,metier.*,controller.*" %>
<% Produit pro=(Produit)request.getAttribute("produit");  %>
<!DOCTYPE html>
<html>
<head>
	<title>Animated Login Form</title>
	<link rel="stylesheet" type="text/css" href="css/style1.css">
        <link rel="stylesheet" href="css/font-awesome.min.css">
	<meta name="viewport" content="width=device-width, initial-scale=1">
</head>
<body>
	<img class="wave" src="img/wave.png">
	<div class="container">
		<div class="img">
			<img src="img/bg.svg">
		</div>
		<div class="login-content">
                    <form action="UpdateProduit" method="POST" >
                        <input type="hidden" name="ida" <% out.println("value="+pro.getId().replaceAll("  ", "")); %> class="input">
                         <input type="hidden" name="description" value="<% out.println(pro.getDescription().replaceAll("  ", "")); %>" class="input">
                          <input type="hidden" name="nom" value="<% out.println(pro.getNom().replaceAll("  ", "")); %>" class="input">
                          <input type="hidden" name="tag" value="<% out.println(pro.getTag().replaceAll("  ", "")); %>" class="input">

                        <img src="img/avatar.svg"><br/><br/>
                        <h3 class="title">Modify Product : <% out.println(pro.getNom()); %></h3><br/><br/>
                        <div class="input-div one">
                            <div class="i">
                                <i class="fa fa-price"></i>
           		   </div>
                            <div class="div">
                                 <h5>Current price :  <% out.println(pro.getPrix()+"$"); %></h5>
                                <input  type="text" name="prix" class="input">
                            </div>
                        </div>
                        <br/><br/>
                    <%
                    if(request.getAttribute("mot")!=null){
                        out.println(request.getAttribute("mot"));
                    }
                    %>
            	<a href="Login">retour</a>
            	<input type="submit" class="btn" value="VALIDER">
            </form>
        </div>
    </div>
</body>
</html>
<script type="text/javascript" src="js/main.js"></script>

