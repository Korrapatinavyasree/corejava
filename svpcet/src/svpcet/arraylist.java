package svpcet;
import java.util.*;
public class arraylist {
	public static void main(String[] args) {
		ArrayList <String> s=new ArrayList <>();
		s.add("Navyasree");
		s.add("Deeraj");
		s.add("omkesh");
		s.add("pavani");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(1,"varshini");
		System.out.println("students"+s);
		s.remove("omkesh");
		System.out.println("students"+s);
		System.out.println("size"+s.size());
		System.out.println("is Navyasree present"+s.contains("Navyasree"));
	}

}
