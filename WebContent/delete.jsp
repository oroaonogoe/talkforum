<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>delete</title>
<link href="style/Q2.css" type="text/css" rel="stylesheet">
</head>
<body>
	<div class="msg">${msg}</div>
	<div class="container">
		<form action="Delete" method="post">
		
		<input type="hidden" name="a" value="${sessionScope.sesUser.userEmail }">
		<input type="hidden" name="b" value="${sessionScope.sesUser.userPassword }">
		
		
			<div class="title">
	        	<div class="h3">Talk</div>
	        	<div class="h2">Delete Account</div>
	        </div>
	        
         	<div style="color:red; margin-left: 10%">${error}</div>
         	
         	
         	<div class="session">
                <div>
                	<input class="in" type="email" name="demail" placeholder="Enter your email">
                </div>
            </div>
            
            <div class="session">
                <div>
                	<input class="in" type="password" name="dpass" placeholder="Enter your password">
                </div>
            </div>
			
			<div class="session">
                <button class="button" type="submit"><span>Delete</span></button>
                <a class="button cancel" href="home.jsp"><span>Back</span></a>
            </div>
		</form>
	</div>
	<div class="footer">&copy;&nbsp;Coders 2019</div>
</body>
</html>