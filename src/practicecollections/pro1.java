package practicecollections;

import java.util.ArrayList;

public class pro1 {
	public static void main(String []args) {
		
		// non generic type of ArrayList
		ArrayList a1 = new ArrayList ();
		a1.add(10);
		a1.add(20.5);
		a1.add("hai");
		a1.add(true);
		a1.add('k');
		System.out.println(a1);
		
		ArrayList a2 = new ArrayList();
		a2.add(15);
		a2.addAll(a1);
		a2.add(1,"start");
		System.out.println(a2);
		
		a2.remove(0);
		System.out.println(a2);
		
		
	}
}
