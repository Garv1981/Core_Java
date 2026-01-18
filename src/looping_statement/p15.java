package looping_statement;
import java.util.*;
public class p15 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		int otp = 145;
		int attempt  = 3;
		int user ;
		
		while(attempt != 0) {
			user = sc.nextInt();
			if(user == otp) {
				System.out.println("otp is correct");
				break;
			}
			System.out.println("wrong otp");
			attempt--;
		}
		System.out.println("all attempts exhaused");
	}
}
