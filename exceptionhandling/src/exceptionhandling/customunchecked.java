package exceptionhandling;
class InvalidAgeException extends RuntimeException{
	InvalidAgeException(String message){
		super(message);
	}
	
}

public class customunchecked {
	static void checkAge(int age) {
		if(age<18) {
			throw new InvalidAgeException("Age must be 18 or above");
		}
		System.out.println("registration is complete");
		
		
	}
	public static void main(String[] args) {
		try {
			checkAge(20);
		}
		catch(InvalidAgeException e) {
			System.out.println(e.getMessage());
		}
	}

}
