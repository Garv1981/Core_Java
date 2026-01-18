package decision_statements;
import java.util.*;
public class $12 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		String quota = sc.nextLine();

		int att = sc.nextInt();
		
		if(att >= 90 && quota.equals("sports")) {
			System.out.println("tier 1");
			return;
		}
		else if(att >=90) {
			System.out.println("tier 2");
		}
		else if(att >= 75){
			System.out.println("tier 3");
		}else {
			System.out.println("rejected");
		}
		
	}
}
