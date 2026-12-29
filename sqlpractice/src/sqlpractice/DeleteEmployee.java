package sqlpractice;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class DeleteEmployee {

	    public static void main(String[] args) {
	        String sql = "DELETE FROM employee WHERE employee_no = ?";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, 2);

	            int result = ps.executeUpdate();

	            if (result > 0) {
	                System.out.println("Employee Deleted Successfully!");
	            } else {
	                System.out.println("Employee Not Found!");
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}

