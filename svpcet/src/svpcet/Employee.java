package svpcet;


public class Employee {
		String name;
		Employee(String name){
			this.name=name;
		}
		void display() {
			System.out.println(name);
		}
		public static void main(String[] args) {
			Employee e=new Employee("Navyasree");
			e.display();
			Employee e1=new Employee("Deeraj");
			e1.display();
		}

	}



