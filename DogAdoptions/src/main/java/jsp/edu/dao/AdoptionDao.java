package jsp.edu.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jsp.edu.connection.ConnectionPool;

public class AdoptionDao {

	
	      public int adoptDog(int userId, int dogId)  {

	        try {
	        	Connection con=ConnectionPool.getConnection();
	        	PreparedStatement ps = con.prepareStatement("insert into adoptions(user_id,dog_id) values(?,?)");
	        
				ps.setInt(1, userId);
				ps.setInt(2, dogId);

			  int result= ps.executeUpdate();
			  ps.close();
			  ConnectionPool.receiveConnection(con);
			  return result;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return 0;
	      }
	      
	        
	        public void viewMyDogs(int userId)  {

	            try {
	            	 Connection con = ConnectionPool.getConnection();

	                 PreparedStatement ps = con.prepareStatement(
	                     "SELECT d.* FROM dogs d JOIN adoptions a ON d.dog_id=a.dog_id WHERE a.user_id=?"
	                 );

	                 ps.setInt(1, userId);

	                 ResultSet rs = ps.executeQuery();

	                 while (rs.next()) {
	                     System.out.println( rs.getInt("dog_id") + " " + rs.getString("dog_name") + " " + rs.getString("breed"));
	                 }

	                 rs.close();
	                 ps.close();
	                 ConnectionPool.receiveConnection(con);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	        }

	        
	        public int returnDog(int userId, int dogId)  {

	           
				try {
					Connection con=ConnectionPool.getConnection();
					  PreparedStatement ps = con.prepareStatement( "delete from adoptions where user_id=? and dog_id=?");
					   ps.setInt(1, userId);
			           ps.setInt(2, dogId);

			            int result= ps.executeUpdate();
			            ps.close();
			            ConnectionPool.receiveConnection(con);
			            
			            return result;
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return 0;
	}
}
