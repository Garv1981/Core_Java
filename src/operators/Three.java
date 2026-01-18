package operators;

public class Three {
	public static void main(String []args) {
		int minutes_left = 16;
		boolean p_c = true;
		int percentage = 59;
		boolean approval = true;
		
		String res = (p_c && percentage < 60 && approval)?"30 minutes extra alloted":"no extra time";
		minutes_left = (p_c && percentage < 60 && approval)?minutes_left+30:minutes_left;
		
		System.out.println(res);
		System.out.println("now time left "+minutes_left+ " minutes");
		
		
	}
}
