package looping_statement;

import java.util.Scanner;

public class p10 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		int a;
		do {
			System.out.println("enter a positive number");
			a = sc.nextInt();
		}while(a <= 0);
		
	}
}
