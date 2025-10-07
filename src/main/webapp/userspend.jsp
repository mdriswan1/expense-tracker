<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>spend amount</title>
    <style>
        *{
            padding: 0%;
            margin: 0%;
            box-sizing: border-box;
        }
        .outer{
            height: 100vh;
            background-color: rgb(61, 88, 238);
            display: flex;
            align-items: center;
            justify-content: center;
            flex-direction: column;
            gap: 20px;

        }
        .outer>h1{
            font-size: 30px;
            text-transform: uppercase;
            text-shadow:1rem;
            font-weight: 900;
            text-decoration: overline;
           
        }
        .outer>form{
            border-radius: 20px;
            height: 300px;
            width: 300px;
            display: flex;
            flex-direction: column;
          gap: 20px;
            background-color: white;
            align-items: center;
            justify-content: center;

        }
        form>input{
            height: 50px;
            width: 80%;
            text-align: center;
            font-weight: 600;
            border-radius: 10px;
            border: 1px solid black;
        }
    </style>
</head>
<body>
    <div class="outer">
        <h1>add your expense</h1>
       <form action="saveexp" method="post">
		<input type="text" name="id" placeholder="enter the id">
		<input type="text" name="purpose" placeholder="enter the purpose">
		<input type="text" name="amount" placeholder="enter the money">
		<input type="submit"> 
	</form>
	
	
	<%
		String error=(String) request.getAttribute("error");
		Boolean flag=(Boolean) request.getAttribute("done");
		if(flag!=null){%>
			<h1 style="color: white;"> <%="added successfully" %></h1>
			<%
			Integer id=(Integer) request.getAttribute("id");
			String name=(String) request.getAttribute("name");
			RequestDispatcher dispatcher=request.getRequestDispatcher("home.jsp");
			dispatcher.forward(request, response);
			%>
		<% }
		
	%>
	
    </div>
    
    
</body>
</html>