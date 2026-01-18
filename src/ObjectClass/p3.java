package ObjectClass;

public class p3 {
	public static void main(String []args) {
		String s1 = "ansh";
		String s2 = "Ansh";
		
//		System.out.println(s1.compareTo(s2)); 
		System.out.println(s1.compareToIgnoreCase(s2)); //0
		
		char[] a = {'d','i','n','g','a'};
		String s = new String(a);
		System.out.println(s);
	}
}
