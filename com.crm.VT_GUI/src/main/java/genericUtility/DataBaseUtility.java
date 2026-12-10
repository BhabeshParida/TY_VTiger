package genericUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DataBaseUtility {
	
	public ResultSet gettingDataFromDB() throws SQLException {
		Connection con=DriverManager.getConnection("jdbc:mysql://49.249.29.4:8888", "root", "Bhabesh@77");
		Statement stmt=con.createStatement();
		ResultSet data=stmt.executeQuery("Select * from vtiger;");
		return data;
		
	}
}
