package generics;
interface Gmclass1<T>{
	void adds(T name);
}
class Gmclass2<T> implements Gmclass1<T>{
	 public void adds(T name) {
		System.out.println(name);
	}
}

public class genericmethod {
	public static void main(String[] args) {
		Gmclass2 a = new Gmclass2();
		a.adds(110);
		a.adds("Java fullstack programming");
		a.adds(95.5);
		a.adds('S');
		
	}


}