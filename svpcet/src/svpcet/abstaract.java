package svpcet;

abstract class Animal {
	abstract void sound();
	void eat() {
		System.out.println("animal is eating");
	}
}
class dog extends Animal{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
}
class cat extends Animal{
	@Override
	void sound() {
		System.out.println("cat meows");
	}
}
public class abstaract{
	public static void main(String[] args) {
		dog a =new dog();
		a.sound();
		cat c =new cat();
		c.sound();
	}
}