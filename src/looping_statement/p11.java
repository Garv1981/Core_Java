package looping_statement;
import java.util.*;
public class p11 {
	public static void main(String []args) {
		boolean exit = false;
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println("video game menu");
			System.out.println("choose no to exit and yes to show the video game menu again");
			String res = sc.nextLine();
			if(res.equals("no")) {
				exit = true;
			}
			
		}while(!exit);
	}
}
