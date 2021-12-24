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
	<% String un = request.getParameter("yu"); %>
	<% String un1 = request.getParameter("yuemail"); %>
	<div class="msg">${msg}</div>
	<div class="container">
  		<form action="QuestionServlet" method="post">
  			<div class="title">
            	<div class="h3">Talk</div>
            	<div class="h2">What do you want to know</div>
            </div>
            
            <div style="color:red; margin-left: 10%">${error}</div>
	
			<div><input type="hidden" value="<%=un%>" name="yu"></div>
			<div><input type="hidden" value="<%=un1%>" name="yuemail"></div>
			
			<div class="session">
                <div>
                	<input class="in" type="text" id="fname" name="questionTitle" placeholder="Question Title.." value="${bean.questionTitle }">
                	 <input type="hidden" name="qcarry" value="${bean.questionTitle }">
                </div>
            </div>
            
            <div class="session">
                <div>
                	<label class="label">Category - </label>
                	<select class="sel" id="country" name="category" value="${bean.category }">
			            <option value="java">Java</option>
						<option value="python">Python</option>
						<option value="javascript">JavaScript</option>
						<option value="swift">Swift</option>
						<option value="object c">Object C</option>
						<option value="c#">C#</option>
						<option value="c">C</option>
						<option value="c++">C++</option>
						<option value="ruby">Ruby</option>
						<option value="php">PHP</option>
						<option value="kotlin">Kotlin</option>
						<option value="go">Go</option>
						<option value="typescript">TypeScript</option>
						<option value="rust">Rust</option>
						<option value="sql">SQL</option>
						<option value="other">Other</option>
			        </select>
                </div>
            </div>
            
            <div class="session">
                <div>
                	<textarea class="in hei" id="subject" name="questionAsk" value="${bean.questionAsk }" placeholder="Write something.."></textarea>
                </div>
            </div>
            
            <div class="session">
                <button class="button margintop" type="submit"><span>Ask</span></button>
                <a class="button cancel" href="home.jsp"><span>Back</span></a>
            </div>
    
  </form>
</div>

	<div class="footer">&copy;&nbsp;Coders 2019</div>
</body>
</html>