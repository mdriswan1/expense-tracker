<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SignIn</title>
</head>
<body>
	<div >
		<form action="save" method="get">
		
		<input type="text" name="id" placeholder="enter the id" required="required">
		<input type="text" name="name" placeholder="enter your name" required="required">
		<input type="text" name="email" placeholder="enter your email" required="required">
		<input type="text" name="password" placeholder="enter your password" required="required">
		<input type="text" name="balance" placeholder="enter your current balance" required="required">
		<input type="submit">
		 	
		
	</form>
	</div>
	<main>
		<%
			String save=(String) request.getAttribute("save");
			String error=(String) request.getAttribute("error");
 			if(error==null){%>
				<h1><%=save %></h1>
			<% }else{%>
					<h1><%=error%></h1>
			<%}
		
		%>
		<a href="userlogin.jsp">LoginIn</a>
	</main>
</body>
</html>