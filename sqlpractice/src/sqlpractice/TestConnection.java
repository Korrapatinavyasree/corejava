package sqlpractice;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class TestConnection {
		    public static void main(String[] args) {

		        String url = "jdbc:mysql://localhost:3306/employee_db";
		        String username = "root";
		        String password = "admin@123";

		        try {
		            Connection con = DriverManager.getConnection(
		                url, username, password);

		            System.out.println("JDBC Connection Successful!");

		            con.close();

		        } catch (SQLException e) {
		            System.out.println("Connection Failed!");
		            e.printStackTrace();
		        }
		    }

}