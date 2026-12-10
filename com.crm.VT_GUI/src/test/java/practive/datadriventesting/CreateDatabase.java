
package practive.datadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class CreateDatabase {

    public static void main(String[] args) throws Exception {

        // Step 1: Register Driver
        Driver d = new Driver();
        DriverManager.registerDriver(d);

        // Step 2: Connect to MySQL
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/mysql",
            "root",
            "Bhabesh@77"
        );

        // Step 3: Create fixed database
        String dbName = "automation";

        Statement stmt = con.createStatement();
        stmt.executeUpdate(
            "CREATE DATABASE IF NOT EXISTS " + dbName
        );

        System.out.println("Database created successfully!");

        // Step 4: Connect to automation database
//        Connection con2 = DriverManager.getConnection(
//            "jdbc:mysql://localhost:3306/" + dbName,
//            "root",
//            "Bhabesh@77"
//        );

        // Step 5: Create Table
//        Statement stmt2 = con.createStatement();

        String query = "CREATE TABLE IF NOT EXISTS employee (" +
                       "id INT PRIMARY KEY, " +
                       "name VARCHAR(50), " +
                       "salary INT)";
        stmt.executeUpdate(query);
        System.out.println(stmt.executeUpdate(query)); //return 0 because employee table is already there so 0 row affected

        System.out.println("Table created successfully!");

        // Step 6: Insert Records
//        Statement stmt3 = con.createStatement();

        String query2 = "INSERT IGNORE INTO employee VALUES " +
                        "(1, 'Bhabesh', 25000), " +
                        "(2, 'Rahul', 30000), " +
                        "(3, 'Amit', 35000)";

        stmt.executeUpdate(query2);

        System.out.println("Records inserted successfully!");

        // Step 7: Fetch Records
//        Statement stmt4 = con.createStatement();

        ResultSet rs = stmt.executeQuery(
            "SELECT * FROM employee"
        );

        // Print table header
        System.out.println("+----+----------+--------+");
        System.out.printf("| %-2s | %-8s | %-6s |%n",
                          "ID", "Name", "Salary");
        System.out.println("+----+----------+--------+");

        // Print table data
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int salary = rs.getInt("salary");

            System.out.printf("| %-2d | %-8s | %-6d |%n",
                              id, name, salary);
        }

        System.out.println("+----+----------+--------+");

        // Step 8: Close Resources
        rs.close();
        stmt.close();
        con.close();
    }
}
