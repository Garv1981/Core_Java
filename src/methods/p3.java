package methods;
import java.util.*;
public class p3 {
	public static int calculate(int a , int b) {
		return a+b;
	}
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		int amount = 10005;
		int deposit = sc.nextInt();
		int total_amount = calculate(deposit , amount);
		System.out.println(total_amount);
		
	}
}
