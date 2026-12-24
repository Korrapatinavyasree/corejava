package Collectionframework;
import java.util.HashMap;
import java.util.Map;
public class mapinterface {
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"Navyasree");
		s.put(102,"deeraj");
		s.put(103,"lizzi");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("lizzi"));
		System.out.println(s.size());
		s.remove(101);
		System.out.println(s);
	}

	

}
