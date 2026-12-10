package genericUtility;

import java.sql.ResultSet;
import java.sql.SQLException;

public class DBTest {
	  public static void main(String[] args) throws SQLException {

	        DataBaseUtility db = new DataBaseUtility();

	        ResultSet rs = db.gettingDataFromDB();

	        while (rs.next()) {

	            System.out.println(rs.getString("url"));
	            System.out.println(rs.getString("browser"));
	            System.out.println(rs.getString("username"));
	        }
	    }

}
