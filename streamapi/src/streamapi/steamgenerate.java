package streamapi;
import java.util.stream.*;
public class steamgenerate {
	public static void main(String[] args) {
		Stream.generate(()->"java")
		.limit(10)
		.forEach(System.out::println);
	}
	

}
