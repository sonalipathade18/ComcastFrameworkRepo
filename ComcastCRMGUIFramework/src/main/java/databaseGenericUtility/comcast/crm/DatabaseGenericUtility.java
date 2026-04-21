package databaseGenericUtility.comcast.crm;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class DatabaseGenericUtility {
	
	
	Connection con;
	
	public void getDbConnection(String url, String username, String password)
	{
		try 
		{
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
		
		Connection con = DriverManager.getConnection(url, username, password);
	}
		
	catch(Exception e)
		{
		
		}
	}
		
public void closeDbconnection() throws Exception
{
try {
	con.close();
} 
catch(Exception e) {
	
}
}

public ResultSet executeConSelectQuery(String query) throws Exception
{
	ResultSet result=null;
	try {
	Statement statmt=con.createStatement();
	
	result = statmt.executeQuery(query);
	}
	catch (Exception e) {
		
	}
	return result;
}

	
		public int executeNonSelectQuery(String query) throws SQLException
		{
			int result =0;
			try {
			Statement state= con.createStatement();
			result = state.executeUpdate(query);
			}
			catch(Exception e) {
				
			}
			return result;
		
}

		public void getDbConnection() {
			// TODO Auto-generated method stub
			
		}

}





