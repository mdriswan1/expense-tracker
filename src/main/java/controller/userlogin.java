package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import user.userdao;
import user.users;
@WebServlet("/userlogin")
public class userlogin extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		userdao dao=new userdao();
		
		
		try {
			List<users> li=dao.fetchall();
			boolean emailcrt=false;
			boolean passcrt=false;
			
			
			
			for(users u:li) {
				if(email.equals(u.getEmail())) {
					emailcrt=true;
					if(password.equals(u.getPassword())) {
						passcrt=true;
						HttpSession session=req.getSession(true);
						req.setAttribute("id", u.getId());
						req.setAttribute("name", u.getName());
						ServletContext Context=getServletContext();
						Context.setAttribute("name", u.getName());
						Context.setAttribute("id", u.getId());
						session.setAttribute("islogin", true);
						RequestDispatcher dispatcher=req.getRequestDispatcher("home");
						dispatcher.forward(req, resp);
						return;
					}
					
					break;
				}
				
				if(!emailcrt) {
					
					req.setAttribute("error", "email not found");
					RequestDispatcher dispatcher=req.getRequestDispatcher("userlogin.jsp");
					dispatcher.include(req, resp);
				}
				else if(!passcrt) {
					
					req.setAttribute("error","password incorrrecr");
					RequestDispatcher dispatcher=req.getRequestDispatcher("userlogin.jsp");
					dispatcher.include(req, resp);
				}
				
			}
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
