package methods;
import java.util.Scanner;
public class p2 {
	public static void print(String name) {
	
		System.out.println(name);
	}
	public static void main(String []args) {
		
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();
		print(name);
	}
}
