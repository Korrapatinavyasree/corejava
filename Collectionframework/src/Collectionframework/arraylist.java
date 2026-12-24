package Collectionframework;
import java.util.*;
public class arraylist {
	public static void main(String[] args) {
		ArrayList<String> a=new ArrayList<>();
		System.out.println("StudentNames:");
		a.add("anju");
		a.add("sanju");
		a.add("Navyasree");
		a.add("chandu");
		a.add("rama");
		a.add(2,"chiru");
		a.forEach(b->System.out.println(b));
		System.out.println(a.size());
	}

}
