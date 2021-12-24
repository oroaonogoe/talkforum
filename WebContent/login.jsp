<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="style/Q2.css" type="text/css" rel="stylesheet">
</head>
<body>
	<div class="msg">${msg}</div>
	<div class="container">
			<a href="index.html"><span class="cross">&#10006;</span></a>
            <form action="LoginServlet" method="post">
                
                <div class="title">
                    <div class="h3">Talk</div>
                    <div class="h2">Sign in with you Email</div>
                </div>
                
                <div style="color:red; margin-left: 10%">${error}</div>
                
                <div class="session">
                    <div><input class="in" type="email" name="email" placeholder="Enter your email address"></div>
                </div>
                <div class="session">
                    <div><input class="in" type="password" name="password" placeholder="Enter your password"></div>
                </div>
                <div class="session">
                	<p>No account?</p><a href="register.jsp">Create One!</a>
                    <button class="button" type="submit"><span>Login</span></button>
                </div>
                
            </form>
        </div>
        <div class="footer">&copy;&nbsp;Coders 2019</div>
</body>
</html>