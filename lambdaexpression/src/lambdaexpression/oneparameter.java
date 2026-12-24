package lambdaexpression;
interface Message{
	void display(String name);
}

public class oneparameter {
	public static void main(String[] args) {
		Message m=name->{
			System.out.println("Welcome to"+name);
		};
		m.display("java");
	}

}
