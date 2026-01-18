package Inheritance;

public class Sub extends Super{
	static {
		System.out.println("no problem");
	}
	static void demo1() {
		System.out.println("from child");
	}
	void test1() {
		System.out.println("from child");
	}
	public static void main(String []args) {
		Sub s = new Sub();
//		demo();
//		s.test();
//		s.test1();
//		demo1();
//		Super s = new Super();
		demo();
		s.test();
//		s.test1();
		demo1();
	}
}
