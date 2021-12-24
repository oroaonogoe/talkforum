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
	<% String a = request.getParameter("yuanswer"); %>
	<% String b = request.getParameter("yuuser"); %>
	<% String c = request.getParameter("id"); %>
	<div class="msg">${msg}</div>
	<div class="container">
		<form action="AUpdate" method="post">
		
			<div class="title">
            	<div class="h3">Talk</div>
            	<div class="h2">Edit Your Comment</div>
            </div>
            
            <div style="color:red; margin-left: 10%">${error}</div>
			
			<div class="session">
                <div>
                	<textarea class="in hei" name="answer"><%=a %></textarea>
					<input name="quser" type="hidden" value="<%=b %>">
					<input name="id" type="hidden" value="<%=c %>">
                </div>
            </div>
			
			<div class="session">
                <button class="button margintop" type="submit"><span>Confirm</span></button>
                <a class="button cancel" href="home.jsp"><span>Back</span></a>
            </div>
            
		</form>
	</div>
	<div class="footer">&copy;&nbsp;Coders 2019</div>
</body>
</html>