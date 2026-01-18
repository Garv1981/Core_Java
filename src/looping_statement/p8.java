package looping_statement;
import java.util.Scanner;
public class p8 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		int code = 123;
		int pass;
		do {
			pass = sc.nextInt();
		}while(pass != code);
	}
}
