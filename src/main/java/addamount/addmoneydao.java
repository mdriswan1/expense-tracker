package addamount;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class addmoneydao {
	


	
		public static final String url="com.mysql.cj.jdbc.Driver";
		public static final String dburl="jdbc:mysql://localhost:3306/expense_db";
		
		
		
		
		
		public Connection establishconnection(String url,String dburl) throws Exception{
			Class.forName(url);
			return DriverManager.getConnection(dburl,"root","RiswAn12@");
			
			
		}
		
		
		public void savesadd(addmoney am) throws Exception{
			Connection c=establishconnection(url, dburl);
			PreparedStatement ps=c.prepareStatement("insert into userspend values(?,?,?,?,?)");
			ps.setInt(1, am.getId());
			ps.setString(2, am.getPurpose());
			ps.setDouble(3, am.getAmount());
			ps.setDouble(4, am.getBalance());
			ps.setString(5, am.getIn_ot());
			ps.executeUpdate();
			ps.close();
			System.out.println("data saved");
			
			
		}
	
}
