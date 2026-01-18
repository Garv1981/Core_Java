package decision_statements;

import java.util.Scanner;

public class $3 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		
		
		if(a%5 == 0 && a%3 == 0) {
			System.out.println("divisible");
		}else {
			System.out.println("not divisible");
		}
	}

}
