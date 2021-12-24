<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>profile</title>
<link href="style/Q2.css" type="text/css" rel="stylesheet">
</head>
<body>
	<div class="msg">${msg}</div>
	<div class="container">
		<c:url value="/edit.jsp" var="editURL">
				<c:param name="email" value="${sessionScope.sesUser.userEmail }"></c:param>
				<c:param name="name" value="${sessionScope.sesUser.userName }"></c:param>
				<c:param name="password" value="${sessionScope.sesUser.userPassword}"></c:param>
				<c:param name="age" value="${sessionScope.sesUser.age }"></c:param>
				<c:param name="gender" value="${sessionScope.sesUser.gender }"></c:param>
		</c:url>                
                <div class="title">
                    <div class="h3">Talk</div>
                    <div class="h2">Your Profile</div>
                </div>
                
                <div style="color:red; margin-left: 10%">${error}</div>
                
                <div class="session">
                    <div class="profile">Email - ${sessionScope.sesUser.userEmail }</div>
                </div>
                <div class="session">
                    <div class="profile">User Name - ${sessionScope.sesUser.userName }</div>
                </div>
                <div class="session">
                    <div class="profile">Password - ${sessionScope.sesUser.userPassword }</div>
                </div>
                <div class="session">
                    <div class="profile">Age - ${sessionScope.sesUser.age }</div>
                </div>
                <div class="session">
                    <div class="profile">Gender - ${sessionScope.sesUser.gender }</div>
                </div>
                <div class="session">
                    <div class="profile">Registered Date - ${sessionScope.sesUser.date }</div>
                </div>
                <div class="session">
                    <a class="button" href="home.jsp"><span>Home</span></a>
                    <a class="button goedit" href="${editURL }"><span>Edit</span></a>
                </div>
        </div>
        <div class="footer">&copy;&nbsp;Coders 2019</div>
</body>
</html>