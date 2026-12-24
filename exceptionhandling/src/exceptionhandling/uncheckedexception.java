package exceptionhandling;
import java.io.*;
public class uncheckedexception {
	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int c=a/b;
			System.out.println(c);
		}
		catch(Exception e) {
			System.out.println("can't divide by zero");
		}
	}

}
