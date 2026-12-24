package streamapi;
import java.util.stream.*;
import java.util.*;
public class filtermethod {
	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(10,20,30,40,25,55,50);
		numbers.stream()
		.filter(n -> n%2==0)
		.forEach(System.out::println);
	}

}
