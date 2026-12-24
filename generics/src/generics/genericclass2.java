package generics;
class G1<T>{
	private T nsss;
	public void Gm1(T nsss) {
		System.out.println(nsss);
	}
	
}

public class genericclass2 {
	public static void main(String[] args) {

		G1<Integer> a = new G1<>();
		a.Gm1(200);
		G1<String> b= new G1<>();
		b.Gm1("Javafullstack");
		G1<Float> c = new G1<>();
		c.Gm1(99.5f);
		G1<Character> d= new G1<>();
		d.Gm1('P');
	}

}