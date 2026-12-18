package svpcet;

public class hierarical {
	static class animal{
		void eat() {
			System.out.println("eating");
		}
	}
	static class dog extends animal{
		void dog() {
			System.out.println("dog");
		}
	}
	static class cat extends animal{
		void cat() {
			System.out.println("cat");
		}
	}
	public static void main(String[] args) {
		dog d=new dog();
		d.dog();
		d.eat();
		cat c=new cat();
		c.cat();
	}
	

}
