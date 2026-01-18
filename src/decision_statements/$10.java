package decision_statements;
import java.util.*;
public class $10 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		int n = str.length();
		
		if(n < 6) {
			System.out.println("weak");
		}else if(n>=6 && n<9) {
			System.out.println("medium");
		}else {
			System.out.println("strong");
		}
	}
}
