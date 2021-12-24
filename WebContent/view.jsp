<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="style/Q1.css" rel="stylesheet" type="text/css">
</head>
<body>
	<button onclick="topFunction()" id="topBtn" title="Go to top">Top</button>
	<div style="color:red;">${error }</div>
	<div class="top">
    	<a href="home.jsp" class="logo">Talk</a>
    	
    	<form action="Search" method="post">
    		<input class="search" type="search" name="qtitle" placeholder="search">
    	</form>
    	
    	
    	
    	
    	<div class="title">
    		<div class="span">${sessionScope.sesUser.userName }</div>
    		<div class="dropdown-content">
			    <a href="profile.jsp" class="aa">View Profile</a>
			    <form action="delete.jsp" method="post">
		       		<input type="hidden" value="${sessionScope.sesUser.userEmail }" name="yuemail">
		       		<input type="hidden" value="${sessionScope.sesUser.userPassword }" name="yupass">
		       		<input class="a" type="submit" value="Delete?">
		       </form>
		       <form action="Logout" method="post">
		       		<input class="a" type="submit" value="Logout">
		       </form>
			</div>
    	</div>
    	
  	</div>
  	
  	<nav>
  		<div class="title category">
    		<div class="span c">Category</div>
    		<div class="dropdown-content dc-right">
			    <a href="java">Java</a>
			  	<a href="python">Python</a>
			  	<a href="javascript">JavaScript</a>
			  	<a href="swift">Swift</a>
			  	<a href="objectc">Object C</a>
			  	<a href="c#">C#</a>
			  	<a href="c">C</a>
			  	<a href="c++">C++</a>
			  	<a href="ruby">Ruby</a>
			  	<a href="php">PHP</a>
			  	<a href="kotlin">Kotlin</a>
			  	<a href="go">Go</a>
			  	<a href="typescript">TypeScript</a>
			  	<a href="rust">Rust</a>
			  	<a href="sql">SQL</a>
			  	<a href="other">Other</a>
			</div>
    	</div>
    	
    	<div class="about"><a class="aboutsss sss" href="about.html">About</a></div>
    	<div class="about"><a class="aboutsss sss" href="home.jsp">Home</a></div>
  		
  		<form action="question.jsp" method="post">
       		<input type="hidden" value="${sessionScope.sesUser.userName }" name="yu">
       		<input type="hidden" value="${sessionScope.sesUser.userEmail }" name="yuemail">
       		<div class="question"><button class="sss" type="submit">Ask question</button></div>
       </form>
  		
  	</nav>
  	
  	<div style="color: white; background-color: tomato; text-align: center">${error }</div>
  	<div style="color: white; background-color: #254dd9; text-align: center">${msg }</div>
  	
  	<div class="container">
  		<div class="box">
  		
  			<h2>Comments</h2>
  			
  			<c:forEach items="${list }" var="item" varStatus="itemCount">	   		
	       		<textarea class="viewtext" readonly>${item.answer }</textarea>
	       		<form action="ACheck" method="post">
	       			<input type="hidden" value="${item.id }" name="id">
	       			<input type="hidden" value="${item.answer }" name="yuanswer">
	       			<input type="hidden" value="${sessionScope.sesUser.userName }" name="yubean">
	       			<input type="hidden" value="${item.userName }" name="yuuser">
	       			<input class="viewbtn" type="submit" value="Edit">
       			</form>
	       		<div class="detail">
		       		<div class="de"><b>User -</b> ${item.userName }</div>
		       		<div class="de"><b>Since -</b> ${item.date }</div>
		       		<div class="de"><b>Answered</b></div>
		       	</div>	       		
       		</c:forEach>
  		</div>
  	</div>
  	<div class="footer">&copy;&nbsp;Coders 2019</div>
  	<script src="js/jquery.js" type="text/javascript"></script>
  <script type="text/javascript" src="js/Q1.js"></script>
</body>
</html>