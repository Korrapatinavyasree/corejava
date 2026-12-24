package Collectionframework;
import java.util.*;
public class linkedlisthashmap {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> a=new LinkedHashMap<>();
		a.put(101,"Arun");
		a.put(102,"Arav");
		a.put(103,"Bala");
		a.put(104,"Aruna");
		a.put(105,"Arunvi");
		a.put(106,"Arun");
		a.remove(102);
		System.out.println(a.containsKey(104));
		System.out.println(a.containsValue("Arun"));
		System.out.println(a.get (103));
		a.forEach((key,value)-> System.out.println(key+"="+value));
		System.out.println(a.size());
		
	}

}
