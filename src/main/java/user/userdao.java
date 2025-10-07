package user;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class userdao {
	public static final String url="com.mysql.cj.jdbc.Driver";
	public static final String dburl="jdbc:mysql://localhost:3306/expense_db";
	
	
	
	
	
	public Connection establishconnection(String url,String dburl) throws Exception{
		Class.forName(url);
		return DriverManager.getConnection(dburl,"root","RiswAn12@");
		
		
	}
	
	
	public void saveuser(users u) throws Exception{
		
		
		Connection c=establishconnection(url, dburl);
		PreparedStatement ps=c.prepareStatement("insert into users values(?,?,?,?,?)");
		
		ps.setInt(1, u.getId());
		ps.setString(2, u.getName());
		ps.setDouble(3, u.getBalance());
		ps.setString(4, u.getEmail());
		ps.setString(5, u.getPassword());
		
		ps.executeUpdate();
		ps.close();
		
		System.out.println("data saved");
	}
	
	public List<users> fetchall() throws Exception{
		Connection c=establishconnection(url, dburl);
		Statement s=c.createStatement();	
		
		ResultSet rs=	s.executeQuery("select * from users");
		ArrayList<users> al=new ArrayList();
		
		
		while(rs.next()) {
			int id=rs.getInt("id");
			String name=rs.getString("name");
			double balance=rs.getDouble("balance");
			String email=rs.getString("email");
			String password=rs.getString("password");
			users u=new users();
			
			u.setId(id);
			u.setBalance(balance);
			u.setName(name);
			u.setEmail(email);
			u.setPassword(password);
			al.add(u);
		}
		return al;
	}
	
	public users fetch(int ids) throws Exception{
		
		Connection c=establishconnection(url, dburl);
		PreparedStatement ps=c.prepareStatement("select * from users where id=?");
		ps.setInt(1, ids);
		ResultSet rs=ps.executeQuery();
		rs.next();
		int id=rs.getInt("id");
		String name=rs.getString("name");
		double balance=rs.getDouble("balance");
		users u=new users();
		u.setId(id);
		u.setBalance(balance);
		u.setName(name);
		
		return u;
	}
	
	public void updatebalance(double bal,int id) throws Exception{
		Connection c=establishconnection(url, dburl);
		PreparedStatement ps=c.prepareStatement("update users set balance=? where id=?");
		ps.setDouble(1, bal);
		ps.setInt(2, id);
		ps.executeUpdate();
		ps.close();
		System.out.println("updated");
	}
}

