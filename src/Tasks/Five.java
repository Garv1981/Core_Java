package Tasks;

public class Five {
	public static void main(String []args) {
		int working_days = 30;
		int attended_days = 27;
		
		float percentage = (attended_days * 100.0f / working_days);
		
		String res = attended_days >= 25 ? "eligible for exam" : "not eligible for exam";
		
		System.out.println("you are "+res);
		System.out.println("your total attendence is "+percentage+"%");
	}
}
