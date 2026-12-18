package svpcet;

public class overload {
	static void dog() {
		System.out.println("hello");
		
	}
	static void dog(int a,int b) {
		System.out.println("hi");
	}
	static void dog(int d,float c) {
		System.out.println("byee");
	}
	public static void main(String[] args) {
		dog();
		dog(10,20);
		dog(10,20f);
	}

}
