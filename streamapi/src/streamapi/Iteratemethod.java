package streamapi;
import java.util.stream.*;
public class Iteratemethod {
	public static void main(String[] args) {
		Stream.iterate(1,n->n+1)
		.limit(1000)
		.forEach(System.out::println);
	}

}
