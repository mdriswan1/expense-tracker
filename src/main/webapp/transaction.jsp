<%@page import="java.util.List"%>
<%@page import="spend.userspend"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>transaction </title>
<style >

*{
padding: 0%;
margin: 0%;
box-sizing: border-box;
}
.outer{
	height: 100vh;
	width: 100%;
	display: flex;
	justify-content: center;
	align-items: center;
	flex-direction: column;
	
	

}
.outer>a{
	width:100px;
	color:black;
	heigth:50px;
	border-radius:10px;
	font-size: 30px;
	text-decoration: none;
	text-align: center;
	border: 1px solid black;
	
	
}
table{

width: 80%;
padding:100px;
text-align: center;

gap:10px;
font-size: 30px;

 

}
th{
font-size:30px;
	border: 1px solid black;
	


</style>

</head>
<body>
	<%
		List<userspend> list=(List)	request.getAttribute("list");
		
	%>
		<div class="outer">
		
		<table>
			<tr>
				<th>purpose</th>
				<th>amount</th>
				<th>in/out</th>
				<th>balance</th>
				
				
			</tr>
			
		<% if(list!=null){
			for(userspend  a:list){ %>
			
			<tr> 
				
				<td><%= a.getPurpose() %></td>
				<td><%= a.getAmount() %></td>
				<td><%= a.getIn_out() %></td>
				<td><%= a.getBalance() %></td>
			
			
			</tr>
			
		
			
		
		<%} 	
		}%>
		
		</table>
		</div>
</body>
</html>