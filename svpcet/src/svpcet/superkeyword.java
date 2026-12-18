package svpcet;

public class superkeyword {
	 static class parent{
		int number=500;
		void display() {
			System.out.println("parent method");
		}
	}
	 static class child extends parent{
		int number=1000;
		void show() {
			System.out.println(super.number);
			System.out.println(number);
			super.display();
		}
	}
		public static void main(String[] args) {
			child c=new child();
			c.show();
		}
	}

