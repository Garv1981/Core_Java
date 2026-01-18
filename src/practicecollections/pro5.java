package practicecollections;

import java.util.ArrayList;

public class pro5 {
	public static void main(String []args) {
		ArrayList a = new ArrayList();
		a.add(10);
		a.add("hai");
		a.add(22);
		a.add(true);
		a.add(10);
		
		System.out.println(a.contains(10));
		System.out.println(a.indexOf(22));
		System.out.println(a.lastIndexOf(10));
		System.out.println(a.get(1));
	}
}
