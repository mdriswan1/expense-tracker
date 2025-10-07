<!DOCTYPE html>
<%@page import="user.users"%>
<%@page import="user.userdao"%>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>home</title>
    <style>
        *{
            padding: 0%;
            margin: 0%;
            box-sizing: border-box;


        }
        .outer{
            height: 100vh;

        }
        nav{
            height: 100px;
            display: flex;
            align-items: center;
            justify-content: space-around;
            background-color: black;
            color: white;
        }
        nav>h1{
            font-size: 30px;
            text-transform: uppercase;
            text-decoration:underline;

        }
        main{
            height: 500px;
            display: flex;
          align-items: center;
          flex-direction: column;
          justify-content: center;
          gap: 50px;
        }
        main>ul{

            height: 300px;
            width: 400px;
            background-color: black;
            display: flex;
            align-items: center;
            flex-direction: column;
            justify-content: center;
            gap: 50px;
        }
        main>ul>li>a{
            font-size: 30px;
            color: white;
            text-decoration: none;
            text-transform: uppercase;
            cursor: pointer;
        }

    </style>
</head>
<body>
	<%
		String name=(String)	request.getAttribute("name");
		Integer id=(Integer) request.getAttribute("id");
		ServletContext context=getServletContext();
		context.setAttribute("id",id );
		
		
		
		
	%>
    <div class="outer">
        <nav>
            <h1>expense tracker</h1>
            <h1> <%=name %></h1>
        </nav>
        <main>
             <ul>
                <li><a href="userspend.jsp">add expense</a></li>
                <li><a href="addmoney.jsp">add money</a></li>
                <li><a href="transaction" id="statement">transaction</a></li>
                        
             </ul>
             <%
             	userdao dao=new userdao();
             	users u=dao.fetch(id);
             	double bal=	u.getBalance();
             %>	
             
             <h1>current balance :<%= bal %></h1>
        </main>
    </div>
    
    
   
</body>
</html>