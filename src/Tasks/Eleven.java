package Tasks;

public class Eleven {
	public static void main(String []args) {
		int age = 45;
		boolean smoking = false;
		boolean drinking = false;
		int health_score = 9;
		
		String res = (age>=25 && !smoking && !drinking && health_score >=8)?"premium applicable":"premium not applicable";
		
		System.out.println(res);
	}
}
