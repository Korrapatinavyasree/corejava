package generics;
class Min<T,U>{
	private T value;
	private U name;
	
public 	void setValue(T value,U name){
		this.value=value;
		this.name=name;
	}
public T getValue() {
	return value;
}
public U getname() {
	return name;
}
}

public class genericclass1 {
	public static void main(String[] args) {
		Min<Integer,String> b1=new Min<>();
		b1.setValue(100,"pavani");
		System.out.println(b1.getValue());
		System.out.println(b1.getname());
		Min<String,Integer> b2=new Min<>();
		b2.setValue("abcd",200);
		System.out.println(b1.getname());
		System.out.println(b1.getValue());
	}
	

}
