package lambdaexpression;
interface Calculator2{
	int multiply(int a,int b);
}
public class withoutcurlybraces {
	public static void main(String[] args) {
		Calculator2 c=(a,b)->a*b;
		System.out.println(c.multiply(20,30));
	}

}
