package Tasks;

public class Eight {
	public static void main(String []args) {
		int marks = 96;
		int family_income = 350000;
		String quota = "NCC Certificate";
		
		String res = (marks >= 85 && family_income < 300000 && (quota == "NCC Certificate" || quota == "Sports"))?"eligible":"not eligible";
		
		System.out.println("you are "+res);
	}
}
