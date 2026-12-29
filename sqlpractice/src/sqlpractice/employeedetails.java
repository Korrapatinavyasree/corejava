package sqlpractice;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class employeedetails {

		public static void main(String[] args) {
			String sql = "SELECT * FROM employee";
			try(Connection con=DBConnection.getConnection();
					PreparedStatement ps=con.prepareStatement(sql);
					ResultSet rs=ps.executeQuery()){
				while(rs.next()) {
					System.out.println("Employee_no: "+
							rs.getInt("employee_no"));
					System.out.println("Name: "+
							rs.getString("name"));
					System.out.println("Salary: "+
							rs.getDouble("salary"));
					System.out.println("--------------------------");
				}
			}catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

