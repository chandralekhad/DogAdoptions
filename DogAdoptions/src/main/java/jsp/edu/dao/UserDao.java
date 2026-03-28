package jsp.edu.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jsp.edu.connection.ConnectionPool;
import jsp.edu.entity.User;

public class UserDao {
			
		public int register(User u)
		{
			int result=0;
			
			try 
			{
				Connection con=ConnectionPool.getConnection();
				 PreparedStatement checkPs = con.prepareStatement( "SELECT * FROM users WHERE email = ?");
				        checkPs.setString(1, u.getEmail());

				        ResultSet rs = checkPs.executeQuery();

				        if (rs.next()) 
				        {
				            System.out.println("Email already registered");

				            rs.close();
				            checkPs.close();
				            ConnectionPool.receiveConnection(con);
				            return 0;
				        }
				        
				PreparedStatement ps = con.prepareStatement("insert into users(user_id,name,email,password) values(?,?,?,?)");
				ps.setInt(1,u.getUser_id());
				ps.setString(2,u.getName());
				ps.setString(3,u.getEmail());
				ps.setString(4,u.getPassword());
				
				result= ps.executeUpdate();
				ps.close();
				ConnectionPool.receiveConnection(con);
			}
			catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return result;
	}	
		
		public int login(String email,String password)
		
		{
			try 
			{
			    Connection con=ConnectionPool.getConnection();
				PreparedStatement ps = con.prepareStatement("select * from users where email=? and password=?");
				ps.setString(1,email);
				ps.setString(2, password);
				
				 ResultSet rs= ps.executeQuery();
				 int userId = 0;
		            if (rs.next()) {
		                userId = rs.getInt("user_id");
		            }

		            rs.close();
		            ps.close();
		            ConnectionPool.receiveConnection(con);

		            return userId;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		return 0;
	}
}


