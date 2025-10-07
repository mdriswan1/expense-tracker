package spendcontroller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import spend.spenddao;
import spend.userspend;
import user.userdao;
import user.users;
@WebServlet("/saveexp")
public class savespend extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		userdao dao=new userdao();
		int id=Integer.parseInt(req.getParameter("id"));
		String purpose=req.getParameter("purpose");
		double amount=Double.parseDouble(req.getParameter("amount"));
		
		try {
			users u=dao.fetch(id);
			double balance=u.getBalance();
			double upbal=balance-amount;
			dao.updatebalance(upbal, id);
			
			String in_out="out -";
			userspend us=new userspend();
			us.setAmount(amount);
			us.setIn_out(in_out);
			us.setBalance(balance-amount);
			us.setPurpose(purpose);
			us.setId(id);
			spenddao da1=new spenddao();
			da1.savesp(us);
			
			req.setAttribute("done", true);
			req.setAttribute("id", u.getId());
			req.setAttribute("name", u.getName());
			RequestDispatcher dispatcher=req.getRequestDispatcher("userspend.jsp");
			dispatcher.forward(req, resp);
			
			
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			req.setAttribute("error", e.getMessage());
			RequestDispatcher dispatcher=req.getRequestDispatcher("userspend.jsp");
			dispatcher.forward(req, resp);
		}
	
		
	}
}
