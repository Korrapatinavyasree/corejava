package streamapi;
import java.util.*;
public class distinct {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(10,20,30,10,30,20,40);
		number.stream()
		.distinct()
		.forEach(System.out::println);
	}

}
