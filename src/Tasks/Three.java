package Tasks;

public class Three {
	public static void main(String []args) {
		int age = 65;
		int monthly_salary = 30000;
		int credit_score = 740;
		
		String result = ((age >= 21 && age <= 60)&& monthly_salary >=25000 && credit_score >= 700)?"eligible":"not eligible";
		
		System.out.println("The person is "+result+" for loan.");
	}
}
