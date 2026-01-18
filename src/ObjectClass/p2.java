package ObjectClass;

public class p2 {
	public static void main(String []args) {
		String s1 = "hai";
		String s2 = "bye";
		String s3 = s2;
		System.out.println(s2 == s3);
		s3="hello";
		System.out.println(s2 == s3);
	}
}
