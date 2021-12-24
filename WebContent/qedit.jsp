<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>edit</title>
<link href="style/Q2.css" type="text/css" rel="stylesheet">
</head>
<body>
	<% String a = request.getParameter("yuqask"); %>
	<% String b = request.getParameter("yuuser"); %>
	<% String c = request.getParameter("carry"); %>
	<div class="container">
		<form action="QUpdate" method="post">
		
			<div class="title">
            	<div class="h3">Talk</div>
            	<div class="h2">Edit Your Post</div>
            </div>
            
            <div style="color:red; margin-left: 10%">${error}</div>
			        
            <div class="session">
                <div>
                	<textarea class="in hei" name="qask"><%=a %></textarea>
                	<input name="quser" type="hidden" value="<%=b %>">
					<input name="qtitle" type="hidden" value="<%=c %>">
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