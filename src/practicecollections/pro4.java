package practicecollections;

import java.util.*;

public class pro4 {
	public static void main(String []args) {
		ArrayList<Integer> a = new ArrayList<>();
		a.add(10);
		a.add(15);
		a.add(22);
		a.add(30);
		Iterator i  = a.iterator();
//		System.out.println(i.next());
//		System.out.println(i.next());
//		System.out.println(i.next());
//		System.out.println(i.next());
//		System.out.println(a.get(2)); 
		
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		System.out.println();
		ListIterator i1 = a.listIterator(a.size());
		// traversing elements backward direction
		while(i1.hasPrevious()) {
			System.out.println(i1.previous());
		}
	}
}
