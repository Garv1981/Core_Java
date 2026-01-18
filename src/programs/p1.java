package programs;
import java.util.Scanner;
public class p1 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		int temp = num;
		int r = 0;
		while(temp > 0) {
			int d = temp % 10;
			 r = r *10+d;
			temp /= 10;
		}
		
		if(r == num)
			System.out.println("palindrome");
		else
			System.out.println("not palindrome");
	}
}
