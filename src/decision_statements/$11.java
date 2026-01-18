package decision_statements;
import java.util.*;
public class $11 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		int att = sc.nextInt();
		
		if(att < 12) {
			System.out.println("ticket price : 100");
		}
		else if(att >= 12 && att <= 60) {
			System.out.println("ticket price : 200");
		}
		else {
			System.out.println("ticket price : 150");
		}
		
	}
}
