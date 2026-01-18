package looping_statement;

import java.util.Scanner;

public class p14 {
	public static void main(String []args) {
		boolean exit = false;
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println("atm running");
			System.out.println("choose logout to exit");
			String res = sc.nextLine();
			if(res.equals("logout")) {
				exit = true;
			}
			
		}while(!exit);
	}
}
