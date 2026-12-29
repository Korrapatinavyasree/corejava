package sqlpractice;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Updateemployee {
	    public static void main(String[] args) {
	        String sql = "UPDATE employee SET salary = ? WHERE employee_no = ?";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setDouble(1, 55000);
	            ps.setInt(2, 1);

	            int result = ps.executeUpdate();

	            if (result > 0) {
	                System.out.println("Employee Updated Successfully!");
	            } else {
	                System.out.println("Employee Not Found!");
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}


