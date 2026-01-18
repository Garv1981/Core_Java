package looping_statement;

public class p3 {
	public static void main(String []args) {
		int n = 542;
		int sum = 0;
		while(n > 0) {
			int d = n % 10;
			sum += d;
			n /= 10;
		}
		System.out.println(sum);
	}
}
