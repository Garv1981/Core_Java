package practicecollections;
import java.util.*;
public class pro6 {
	public static void main(String []args) {
		LinkedList <Integer> ll  = new LinkedList();
		ll.add(10);
		ll.add(20);
		System.out.println(ll);
		
		for(int i : ll) {
			System.out.println(i);
		}
		System.out.println(ll.size());
	}
}
