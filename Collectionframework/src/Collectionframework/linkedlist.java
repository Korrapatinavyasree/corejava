package Collectionframework;
import java.util.*;
public class linkedlist {
	public static void main(String[] args) {
		LinkedList<Integer> a=new LinkedList<>();
		System.out.println("LinkedList elements Names:");
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		a.add(50);
		a.add(60);
		a.addFirst(2);
		a.addLast(55);
		a.removeFirst();
		a.removeLast();
		a.forEach(b->System.out.println(b));
		System.out.println("Total Elements :"+a.size());
		
		
	}
	

}
