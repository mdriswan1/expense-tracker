package spend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class spenddao {
	public static final String url="com.mysql.cj.jdbc.Driver";
	public static final String dburl="jdbc:mysql://localhost:3306/expense_db";
	
	
	
	
	
	public Connection establishconnection(String url,String dburl) throws Exception{
		Class.forName(url);
		return DriverManager.getConnection(dburl,"root","RiswAn12@");
		
		
	}
	
	
	public void savesp(userspend us) throws Exception{
		Connection c=establishconnection(url, dburl);
		PreparedStatement ps=c.prepareStatement("insert into userspend values(?,?,?,?,?)");
		ps.setInt(1, us.getId());
		ps.setString(2, us.getPurpose());
		ps.setDouble(3, us.getAmount());
		ps.setDouble(4, us.getBalance());
		ps.setString(5, us.getIn_out());
		ps.executeUpdate();
		ps.close();
		System.out.println("data saved");
		
		
	}
	
	public List<userspend> fetchall(int ids) throws Exception{
		Connection c=establishconnection(url, dburl);
		PreparedStatement ps=c.prepareStatement("select * from userspend where id =?");
		ps.setInt(1, ids);
		ResultSet rs=	ps.executeQuery();
		ArrayList list=new ArrayList();
		while(rs.next()) {
			int id=rs.getInt("id");
			String purpose=rs.getString("purpose");
			double amount=rs.getDouble("amount");
			double balance=rs.getDouble("balance");
			String in_out=rs.getString("in/out");
			userspend us=new userspend();
			us.setId(id);
			us.setAmount(amount);
			us.setBalance(balance);
			us.setPurpose(purpose);
			us.setIn_out(in_out);
			list.add(us);
		}
		return list;
	}
}
