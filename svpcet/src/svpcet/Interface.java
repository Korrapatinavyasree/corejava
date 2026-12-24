package svpcet;
public class Interface{

	interface  Animal {
		void sound();
		void eat();

	}
		static class Dog implements Animal{
				public void sound() {
					System.out.println("dog barks");
				}
	public void eat() {
		System.out.println("dog eats biryani");
		}
	public static void main(String[] args) {
		Dog d=new Dog();
		d.sound();
		d.eat();
		}
	}
}
