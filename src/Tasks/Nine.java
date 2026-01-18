package Tasks;

public class Nine {
	public static void main(String []args) {
		int people = 4;
		float bill = 4000f;
		
		float gst = (float)0.18*bill;
		float ans = (bill+gst)/people;
		
		System.out.println("gst amount : "+gst);
		System.out.println("bill per peron is : "+ans);
	}
	
	
}
