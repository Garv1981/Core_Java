package decision_statements;
import java.util.*;
public class $13 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);

		int rating = sc.nextInt();
		
		if(rating == 5) {
			System.out.println("30% hike");
		}
		else if(rating == 4) {
			System.out.println("20% hike");
		}
		else if(rating == 3){
			System.out.println("10% hike");
		}
		else if(rating < 3) {
			System.out.println("no hike");
		}
			
			else {
			System.out.println("error");
		}
		
	}
}
