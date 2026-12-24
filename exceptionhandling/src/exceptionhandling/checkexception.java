package exceptionhandling;
import java.io.*;
public class checkexception {
	public static void main(String[] args) {
		try {
			FileReader file=new FileReader("student.txt");
			System.out.println("file open by Navyasree");
			file.close();
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}

}
