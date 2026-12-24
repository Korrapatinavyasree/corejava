package exceptionhandling;

public class TryCatch {
	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int r=a/b;
			System.out.println(r);
		}
		catch(Exception e) {
			System.out.println(" Navyasree can't divide by zero");
			System.out.println(e.getMessage());
		}
	}

}
