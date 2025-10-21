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
			<img src="img/bg.svg">
		</div>
		<div class="login-content">
                    <form action="Inscription" method="POST">
                        <img src="img/avatar.svg">
                        <h2 class="title">Inscription</h2>
           		<div class="input-div one">
           		   <div class="i">
                                <i class="fa fa-user"></i>
           		   </div>
           		   <div class="div">
                                <h5>Adresse electronique</h5>
                                <input type="text" name="email" autocomplete="off" class="input">
           		   </div>
           		</div>
           		<div class="input-div pass" id="check">
           		   <div class="i" >
                                <i class="fa fa-lock" id="ico"></i>
           		   </div>           		   
                            <div class="div" >
                                <h5>Password</h5>
                                <input type="password" onfocus="hoverer()" autocomplete="off" name="mdp" id="password" class="input">
                                <i class="fa fa-eye" style=" transform:translateX(150px);margin-top:20px;color:gray;z-index: 20;cursor: pointer !important;" onclick="displaya()"></i>
                            </div>
                        </div>
                        <i class="textbox text-center"></i>
                        <br>
                        <div class="input-div one">
                            <div class="i">
                                <i class="fa fa-user"></i>
           		   </div>
                            <div class="div">
                                <h5>Nom</h5>
                                <input autocomplete="off" type="text" name="nom" class="input">
                            </div>
                        </div>
                        <div class="input-div one">
                            <div class="i">
                                <i class="fa fa-user"></i>
           		   </div>
                            <div class="div">
                                 <h5>Prenom</h5>
                                <input autocomplete="off" type="text" name="prenom" class="input">
                            </div>
                        </div>
                        <div class="input-div one">
                            <div class="i">
                                <i class="fa fa-user"></i>
           		   </div>
                            <div class="div">
                                <h5>Age</h5>
                                <input type="text" autocomplete="off" name="age" class="input">
                            </div>
                        </div>
                        <div class="input-div one">
                            <div class="i">
                                <i class="fa fa-user"></i>
           		   </div>
                            <div class="div">
                                <h5>Adresse</h5>
                                <input type="text" autocomplete="off" name="adresse" class="input">
                            </div>
                        </div>
                            <br/><br/>
                            <b>Sexe</b>
                            <input type="radio" name="sexe" value="M" checked>
                            <b>M</b>
                            <input type="radio" name="sexe" value="F">
                            <b>F</b>


                        <br/><br/>

                    <%
                    if(request.getParameter("mot")!=null){
                        out.println(request.getParameter("mot"));
                    }
                    %>
            	<a href="index.jsp">retour</a>
            	<input type="submit" class="btn" value="S'inscrir">
            </form>
        </div>
    </div>
</body>
</html>
<script type="text/javascript" src="js/main.js"></script>
