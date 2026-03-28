package jsp.edu.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jsp.edu.connection.ConnectionPool;

public class DogDao {
	
		  
		  public void viewDogs() {
		        try {
		            Connection con = ConnectionPool.getConnection();

		            PreparedStatement ps = con.prepareStatement( "SELECT * from dogs" );

		            ResultSet rs = ps.executeQuery();

		            System.err.println("ID  Name  Breed  Age  Status");

		            while (rs.next()) {
		                System.out.println(
		                        rs.getInt("dog_id") + " " + rs.getString("dog_name") + " " + rs.getString("breed") + " " +  rs.getInt("age") + " " +  rs.getString("status"));
		            }

		            rs.close();
		            ps.close();
		            ConnectionPool.receiveConnection(con);
		        }
		            catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					  }      
		       }
			  
			  public int updateStatus(int dogId,String status) {
				  
				  try 
				  {
					  Connection con = ConnectionPool.getConnection();
				      PreparedStatement ps = con.prepareStatement("Update dogs set status=? where dog_id=?");
					  ps.setString(1, status);
					  ps.setInt(2, dogId);
					  
					  int result=ps.executeUpdate();
					  ps.close();
			           ConnectionPool.receiveConnection(con);

			            return result;
				  } catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				  }
				  return 0;
				 
	
		  }

				  public boolean isDogAvailable(int dogId) {

					    try {
					        Connection con = ConnectionPool.getConnection();

					        PreparedStatement ps = con.prepareStatement( "SELECT status FROM dogs WHERE dog_id=?");
					        ps.setInt(1, dogId);

					        ResultSet rs = ps.executeQuery();

					        if (rs.next()) {
					            String status = rs.getString("status");

					            if (status.equalsIgnoreCase("Available")) {
					                return true;  
					            }
					        }

					        rs.close();
					        ps.close();
					        ConnectionPool.receiveConnection(con);

					    } catch (Exception e) {
					        e.printStackTrace();
					    }
				return false;
			  }
	}

