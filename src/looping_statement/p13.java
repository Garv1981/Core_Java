package looping_statement;
import java.util.Scanner;
public class p13 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		int amount = 500;
		
		while(amount != 0) {
			int price = sc.nextInt();
			if(amount - price < 0) {
				System.out.println("you cannot do the transaction due to less balance");
			}else {
				amount -= price;
			}
		}
	}
}
