package com.student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
public class StudentManagement {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Student Name:");
		String name=sc.nextLine();
		System.out.print("Enter Email: ");
		String email=sc.nextLine();
		System.out.print("Enter Age: ");
		int age=sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Course: ");
		String course=sc.nextLine();
		String sql="INSERT INTO student"
				+"(name,email,age,course)"
				+"VALUES(?,?,?,?)";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setInt(3, age);
			ps.setString(4, course);
			int result=ps.executeUpdate();
			if(result>0) {
				System.out.println("Student Inserted Successfully!");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}sc.close();
	}
}
					
