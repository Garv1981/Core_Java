package typecasting;

public class first {
	public static void main(String []args) {
		//widening
		char ch = 'A';
		double d = ch;
		
		byte b = 12;
		int ans = b;
		
		float res = ans;
		
		System.out.println(d);
		System.out.println(ans);
		System.out.println(res);
	}
}
