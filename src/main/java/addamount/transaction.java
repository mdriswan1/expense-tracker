package addamount;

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

import spend.spenddao;
import spend.userspend;
@WebServlet("/transaction")
public class transaction extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	ServletContext context=getServletContext();
	Integer id=(Integer) context.getAttribute("id");
		spenddao sp=new spenddao();
		try {
			List<userspend> li=sp.fetchall(id);
			
			
			req.setAttribute("list", li);
			RequestDispatcher dispatcher=req.getRequestDispatcher("transaction.jsp");
			dispatcher.forward(req, resp);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
