package generics;
class Box1<T>{
	private T value;
	public void setValue(T value) {
		this.value=value;
	}
	public T getValue() {
		return value;
	}
}
public class genericclass {
	public static void main(String[] args) {
		Box1<Integer> b1=new Box1<>();
		b1.setValue(100);
		System.out.println(b1.getValue());
		Box1<String> b2=new Box1<>();
		b2.setValue("abcd");
		System.out.println(b2.getValue());
	}

}
