package polymorphism;

public class Student extends Parent{
	
		static int a = 20;
		void demo() {
			System.out.println("from child" + super.a);
			super.demo();
	}
		public static void main(String []args) {
			Student s = new Student();
			System.out.println(a);
			s.demo();
		}
}
