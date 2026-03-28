package jsp.edu.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {
	
		//step 1:create an class with the name of connectionPool 
		private static String url="jdbc:mysql://localhost:3306/dog_center?user=root&password=sql123";
		
		//step 2:create an array list for storing the connection object
		 static List<Connection> connectionpool = new ArrayList<Connection>();

		//create an connection pool size
		 static final int poolSize = 5;
	
		//step 3:create an method to generate the connection objects
		private static  Connection createConnection() {
			try
			{
		       return DriverManager.getConnection(url);
			}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
			return null;
		}
		
		//step 4:initialize the connectionPool
		static {
		        try {
		            Class.forName("com.mysql.cj.jdbc.Driver");

		            for (int i = 0; i < poolSize; i++) {
		                connectionpool.add(createConnection());
		            }

		        } catch (ClassNotFoundException e) {
		            e.printStackTrace();
		        }
		    }
	
	//step 5:create an getConnection method for the user
	public static Connection getConnection()
	{
		if(!connectionpool.isEmpty())
		{
			return connectionpool.remove(0);
		}
		return createConnection();
	}

      //step 6:create an receiveConnection method to get the connection object back to the pool
	 
	  public static void receiveConnection(Connection con)
	  {
		   if(connectionpool.size()<poolSize)
		  {
			  connectionpool.add(con);
		  }
		   
		  else 
		  {
		  try
		  {
			  con.close();
		  }catch(SQLException e)
		  {
			  e.printStackTrace();
		  }
		 }
	  }
}




