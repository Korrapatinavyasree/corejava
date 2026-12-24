package Collectionframework;
import java.util.*;
public class linkedlisthashset {
	public static void main(String[] args) {
	LinkedHashSet<Integer> a = new LinkedHashSet<>();
	
	System.out.println("LinkedHashset Elements:");
	a.add(10);
	a.add(20);
	a.add(30);
	a.add(40);
	a.add(50);
	a.add(60);
	a.add(70);
	a.remove(20);
	a.forEach(b ->System.out.println(b));
	System.out.println("Does 40 exist: "+a.contains(40));
	System.out.println("Total Elements: "+a.size());
	}
	
	
	

}
