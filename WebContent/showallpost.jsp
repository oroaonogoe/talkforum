<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Talk</title>
<link href="style/Q1.css" rel="stylesheet" type="text/css">
</head>
<body>
	<button onclick="topFunction()" id="topBtn" title="Go to top">Top</button>
	<div class="top">
    	<a href="home.jsp" class="logo">Talk</a>
    	
    	<form action="Search" method="post">
    		<input class="search" type="search" name="qtitle" title="search" placeholder="search">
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
		       		<input type="hidden" value="${sessionScope.sesUser.userEmail }" name="yuemail">
		       		<input class="a" type="submit" value="Logout">
		       </form>
			</div>
    	</div>
    	
  	</div>
  	
  	<nav id="myDIV">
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
    	<div class="about border"><a class="aboutsss sss" href="home.jsp">Home</a></div>
  		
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
  		
  			<h2>New Post</h2>
  			
  			<c:forEach items="${list }" var="item" varStatus="itemCount">	   		
	       		<button class="accordion">
		       		<div class="qtitle"><b>Q: </b>${item.questionTitle }</div>
		       		<div class="qdate"><b>Since -</b> ${item.date }</div>
		       		<div class="qcategory"><b>Category -</b> ${item.category }</div>
	       		</button>
       		
	       		<div class="panel">
	       			<textarea readonly>${item.questionAsk }</textarea> <!-- this is question ask area -->
	       			
	       			<!-- This form will carry question ask and user name to update question ask by param name yuask, yubean as down below -->
	       			
	       			
	       			<!-- This form will carry question title, user email and user name to update question ask by param name carry,yu, yuemail as down below -->
	       			<form action="answer.jsp" method="post">
	       				<input type="hidden" value="${item.questionTitle }" name="carry">
	       				<input type="hidden" value="${sessionScope.sesUser.userName }" name="yu">
	       				<input type="hidden" value="${sessionScope.sesUser.userEmail }" name="yuemail">
	       				<input class="button" type="submit" value="Comment">
	       				<input class="button" type="submit" value="View All Comments" formaction="view1.jsp">
	       				
	       				<input type="hidden" value="${item.questionTitle }" name="carry">
	       				<input type="hidden" value="${item.questionAsk }" name="yuqask">
	       				<input type="hidden" value="${sessionScope.sesUser.userName }" name="yubean">
	       				<input type="hidden" value="${item.userName }" name="yuuser">
	       				<input formaction="QCheck" class="button" type="submit" value="Edit">
	       			</form>
	       			
	       		</div>
	       		
	       		<div class="detail">
			       		<div class="de"><b>User -</b> ${item.userName }</div>
			       		<div class="de"><b>Since -</b> ${item.date }</div>
			       		<div class="de"><b>Asked</b></div>
	       		</div>
	       		
       		</c:forEach>
  			
  		</div>
  	</div>
  	 <div class="footer">&copy;&nbsp;Coders 2019</div> 
  <script src="js/jquery.js" type="text/javascript"></script>
  <script type="text/javascript" src="js/Q1.js"></script>
	
</body>
</html>