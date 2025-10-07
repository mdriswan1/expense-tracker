package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mysql.cj.xdevapi.Session;

import user.userdao;
import user.users;
@WebServlet("/save")
public class saveuser extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int id=Integer.parseInt(req.getParameter("id"));
		String name=req.getParameter("name");
		double balance=Double.parseDouble(req.getParameter("balance"));
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		users u=new users();
		
		u.setId(id);
		u.setName(name);
		u.setBalance(balance);
		u.setEmail(email);
		u.setPassword(password);
		
		userdao dao=new userdao();
		
		try {
			dao.saveuser(u);
			req.setAttribute("save", "saved successfully");
			RequestDispatcher dispatcher=req.getRequestDispatcher("signin.jsp");
			dispatcher.forward(req, resp);
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			req.setAttribute("error",e.getMessage());
			RequestDispatcher dispatcher=req.getRequestDispatcher("signin.jsp");
			dispatcher.forward(req, resp);
			
		}
	}
	
	
}
