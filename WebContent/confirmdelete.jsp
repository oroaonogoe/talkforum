<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>delete</title>
<link href="style/de.css" rel="stylesheet" type="text/css">
</head>
<body>
	<div class="s">
		
		Warmning! ${confirm }
	
		<form action="ConfirmDelete" method="post">
			<input type="hidden" name="a" value="${sessionScope.sesUser.userEmail }">
			<input type="hidden" name="b" value="${sessionScope.sesUser.userPassword }">
			<input class="btn" type="submit" value="Yes">
			<input class="btn" type="submit" formaction="delete.jsp" value="No"> 
		</form>
	</div>
</body>
</html>