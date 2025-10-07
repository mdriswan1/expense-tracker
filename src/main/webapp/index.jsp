<html>
<body>
	<%
	
		RequestDispatcher dispatcher=request.getRequestDispatcher("userlogin.jsp");
		dispatcher.forward(request, response);
	%>
</body>
</html>
