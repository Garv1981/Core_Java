package decision_statements;
import java.util.*;


public class first {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		
		switch(str) {
		case "monday" :
			System.out.println("DOSA");
			break;
		case "tuesday" :
			System.out.println("IDLY");
			break;
		case "wednesday":
			System.out.println("PARATHA");
			break;
		default:
			System.out.println("EAT WHATEVER YOU WANT");
		}
	}
}
