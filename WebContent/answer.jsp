<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>answer</title>
<link href="style/Q2.css" type="text/css" rel="stylesheet">
</head>
<body>
	<% String un = request.getParameter("carry"); %> <!-- carry question title from question table -->
	<% String un1 = request.getParameter("yu"); %>  <!-- carry User name from user table -->
	<% String un2 = request.getParameter("yuemail"); %>  <!-- carry User email from user table -->
	<div class="msg">${msg}</div>
	<div class="container">
	  	<form action="AnswerServlet" method="post">
			<div class="title">
	        	<div class="h3">Talk</div>
	        	<div class="h2">Comment</div>
	        </div>
	        
	         <div style="color:red; margin-left: 10%">${error}</div>
	
	
			<div>
			  	<input type="hidden" value="<%=un%>" name="carry">
			  	<input type="hidden" value="<%=un1%>" name="yu">
			  	<input type="hidden" value="<%=un2%>" name="yuemail">
		   </div>
			
			<div class="session">
                <div>
                	<textarea class="hei in" id="subject" name="answer" value="${bean.answer }" placeholder="Write something.."></textarea>
                </div>
            </div>
            
            <div class="session">
                <button class="button margintop" type="submit"><span>Send</span></button>
                <a class="button cancel" href="home.jsp"><span>Back</span></a>
            </div>
  	</form>
	</div>
	
</body>
</html>