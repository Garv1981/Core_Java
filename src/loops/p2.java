package loops;

public class p2 {
	public static void main(String []args) {
		for(char ch = 'a' ; ch <= 's';ch++) {
			if((int)ch % 2 == 0) {
				System.out.println(ch + " -> "+(int)ch);
			}
		}
	}
}
