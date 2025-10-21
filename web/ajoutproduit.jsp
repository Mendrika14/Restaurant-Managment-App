<%-- 
    Document   : inscription
    Created on : 27 avr. 2022, 09:56:00
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page session="true" %>
<%@ page import = "javax.servlet.http.*,javax.servlet.*" %>

<%@ page import="model.*,metier.*,controller.*" %>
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
                    <img src="img/db.svg">
		</div>
		<div class="login-content">
                    <form action="AddProduct" method="POST" enctype="multipart/form-data">
                        <img src="img/vc.png">
                        <h3 class="title">Ajout Produit</h3><br/>
           		<div class="input-div one">
                            <div class="i">
                                <i class="fa fa-play"></i>
           		   </div>
                            <div class="div">
                                <h5>Nom</h5>
                                <input type="text" name="nom" class="input">
           		   </div>
           		</div>
                        <div class="input-div one">
                            <div class="i">
                                <i class="fa fa-globe"></i>
           		   </div>
                            <div class="div" >
                                <h5>Tag :   xxxxx,xxxxx,...</h5>
                                <input type="text"  name="tag" class="input">
           		   </div>
           		</div>
                        
                            <div class="input-div one">
                            <div class="i">
                                <i class="fa fa-money"></i>
           		   </div>
                            <div class="div">
                                 <h5>Prix</h5>
                                <input  type="text" name="prix" class="input">
                            </div>
                        </div>
                        <div class="choix">
                            <br/><br/>
                            <input type="file" name="file"  id="image-input" style="display: none;"></p>
                            <p><label for="image-input" id="labe" style="cursor: pointer;">Upload Image</label></p>
                            <br><br>
                            <div id="display-image"><br><br><br><br><br><br> <br><br><br><br><br><br></div>
                        </div>
                        <br><br>
                        <div class="choix">
                        <b>Description</b><br/><br/>
           		</div>
                        <textarea name="description" style="text-align: center;font-family: Arial, Helvetica, sans-serif;" cols=50 id="desc" rows="10" ></textarea>
                        <br/><br/>

                    <%
                    if(request.getParameter("mot")!=null){
                        out.println(request.getParameter("mot"));
                    }
                    %>
            	<a href="Login">retour</a>
            	<input type="submit" class="btn" value="Login">
            </form>
        </div>
    </div>
</body>
</html>
<script type="text/javascript" src="js/main.js"></script>
