package lambdaexpression;
@FunctionalInterface
interface Message1{
	void show();
}
public class functionalinterface {
	public static void main(String[] args) {
		Message1 m=new Message1() {
			public void show() {
				System.out.println("i am Navyasree");
			}
		};
		m.show();
	}

}
