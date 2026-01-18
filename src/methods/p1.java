package methods;

public class p1 {
	public static void greet() {
		System.out.println("welcome");
	}
	public static void main(String []args) {
		boolean login = true;
		if(login) {
			greet();
		}else {
			System.out.println("please login first");
		}
	}
}
