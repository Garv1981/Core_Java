package operators;

public class Eight {
	public static void main(String []args) {
		int score = 142;
		int bonus_points = 50;
		boolean c_w_t = true;
		boolean cheats= false;
		
		boolean res = (score > 100 && c_w_t && !cheats );
		String result = res ? "eligible for bonus points" : "not eligible";
		score  = res ? score + bonus_points : score ;
		
		System.out.println(result);
		System.out.println("total score is "+score);
	}
}
