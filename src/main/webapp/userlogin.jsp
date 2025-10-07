<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="userlogin" method="get">
	
		<input type="text" name="email" placeholder="enter your email" required="required">
		<input type="text" name="password" placeholder="enter your password" required="required">
		<input type="submit">
	</form>
	<a href="signin.jsp">Signup</a>
	<%
		String error=(String) request.getAttribute("error");
	if(error!=null){%>
		<h1><%=error %></h1>
	<% }
		
	%>
	
</body>
</html>