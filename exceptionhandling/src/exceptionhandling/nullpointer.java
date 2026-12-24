package exceptionhandling;

public class nullpointer {
	private static String name;

	public static void main(String[] args) {
		name = null;
		try {
			System.out.println(name.length());
		}
		catch(NullPointerException e) {
			System.out.println(e.getMessage());
		}
	}

}
