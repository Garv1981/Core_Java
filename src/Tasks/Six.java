package Tasks;

public class Six {
	public static void main(String []args) {
		int weight = 500;
		int q_score = 7;
		
		String res = ((weight >= 450 && weight <= 550)&& q_score >= 8)?"Accepted":"Rejected";
		System.out.println(res);
	}
}
