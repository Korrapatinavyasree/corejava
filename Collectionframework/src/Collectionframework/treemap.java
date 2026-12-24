package Collectionframework;
import java.util.*;
public class treemap {
	public static void main(String[] args) {
		TreeMap<Integer, String> a=new TreeMap<> ();
		a.put(50,"Arun");
		a.put(10,"Ravi");
		a.put(40,"Bala");
		a.put(20,"Kumar");
		a.put(30,"Raju");
		a.put(30,"Manoj");
		a.put(60,"Arun");
		a.remove(20);
		System.out.println(a.containsKey(40));
		System.out.println(a.containsValue("Arun"));
		System.out.println(a.get(30));
		a.forEach((key, value) -> System.out.println(key +" = "+value));
		System.out.println(a.firstKey());
		System.out.println(a.lastKey());
		System.out.println(a.higherKey(30));
		System.out.println(a.lowerKey(30));
		System.out.println(a.size());
		
	}

}
