package Collectionframework;
import java.util.*;
public class hashset {
	public static void main(String[] args) {
		HashSet<Integer> a = new HashSet<>();
		System.out.println("HashSet Elements:");
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		a.add(50);
		a.add(30);
		a.remove(20);
		a.add(60);
		a.forEach(b-> System.out.println(b));
		System.out.println("Does 40 exist: "+a.contains(40));
		System.out.println(a.size());
		
	}

}
