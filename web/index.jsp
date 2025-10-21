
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
			<form action="Login" method="POST">
				<img src="img/avatar.svg">
				<h2 class="title">Login</h2>
           		<div class="input-div one">
           		   <div class="i">
                                <i class="fa fa-user"></i>
           		   </div>
           		   <div class="div">
                                <h5>Username</h5>
                                <input type="text" autocomplete="off" name="Email" class="input">
           		   </div>
           		</div>
           		<div class="input-div one">
           		   <div class="i"> 
           		    	<i class="fa fa-lock"></i>
           		   </div>
           		   <div class="div">
                            <h5>Password</h5>
                            <input type="password" name="Mdp" id="password" class="input">
                            <i class="fa fa-eye" style=" transform:translateX(150px);margin-top:20px;color:gray;z-index: 20;cursor: pointer !important;" onclick="displaya()"></i>

                           </div>
                        </div>

            	<a href="inscription.jsp">S'inscrir?</a>
                <br/><br/>
                <%
                if(request.getParameter("mot")!=null){
                    out.println(request.getParameter("mot"));
                }
                %>
                <br/>
            	<input type="submit" class="btn" value="Login">
            </form>
        </div>
    </div>
    <script type="text/javascript" src="js/main.js"></script>
</body>
</html>
