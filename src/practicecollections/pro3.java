package practicecollections;

import java.util.ArrayList;

public class pro3 {
	public static void main(String []args) {
		ArrayList<Integer> a = new ArrayList<>();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		a.addFirst(50);
		a.addLast(60);
		System.out.println(a);
		
		ArrayList<String>colors = new ArrayList<>();
		colors.add("red");
		colors.add("green");
		colors.add("blue");
		colors.add("white");
		
		System.out.println(colors);
		
		for(String var : colors) {
			System.out.println(var);
		}
	}
}
