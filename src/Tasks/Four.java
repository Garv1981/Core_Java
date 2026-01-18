package Tasks;

public class Four {
	public static void main(String []args) {
		float data_limit = 2.0f;
		float data_used = 1.8f;
		
		float result = (float) data_used*100/data_limit;
		float per_used = (float)0.90 * data_limit;
		
		String res = (data_used >= per_used)?"Alert":"No Alert";
		
		System.out.println(res);
		System.out.println("percentage used : "+result+"%");
	}
}
