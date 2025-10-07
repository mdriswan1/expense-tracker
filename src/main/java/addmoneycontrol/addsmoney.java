package addmoneycontrol;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import addamount.addmoney;
import addamount.addmoneydao;
import spend.spenddao;
import spend.userspend;
import user.userdao;
import user.users;
@WebServlet("/addmoney")
public class addsmoney extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		userdao dao=new userdao();
		int id=Integer.parseInt(req.getParameter("id"));
		String purpose=req.getParameter("purpose");
		double amount=Double.parseDouble(req.getParameter("amount"));
		
		try {
			users u1=dao.fetch(id);
			double balance=u1.getBalance();
			double upbal=balance+amount;
			dao.updatebalance(upbal, id);
			String in_out="in +";
		
			addmoney am=new addmoney();
			am.setIn_ot(in_out);
			am.setAmount(amount);
			am.setBalance(balance+amount);
			am.setPurpose(purpose);
			am.setId(id);
			addmoneydao da1=new addmoneydao();
			da1.savesadd(am);
			req.setAttribute("done", true);
			req.setAttribute("id",id);
			req.setAttribute("name", u1.getName());
			req.setAttribute("bal", u1.getBalance());
			RequestDispatcher dispatcher=req.getRequestDispatcher("addmoney.jsp");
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
