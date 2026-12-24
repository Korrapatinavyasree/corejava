package Collectionframework;
import java.util.HashMap;
public class hashmap {
	public static void main(String[] args) {
		HashMap <Integer,String> s=new HashMap<>();
		s.put(01,"Navyasree");
		s.put(02,"Deeraj");
		s.put(03,"Omkesh");
		s.put(05,"Varshini");
		System.out.println(s.get(01));
		System.out.println(s.containsValue("Lizzi"));
		System.out.println(s.containsKey(02));
		System.out.println(s.containsValue("Navyasree"));
		System.out.println(s.size());
		System.out.println(s.isEmpty());
	}
	
	

}
