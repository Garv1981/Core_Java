package operators;

public class Seven {
	public static void main(String []args) {
		int units = 300;
		boolean commercial_c = true;
		int r_p_u = 9 ; 
		int tax = (units - 300)*r_p_u;
		int bill = units * r_p_u;
		
		boolean result = (units > 300 && commercial_c);
		bill = result ? bill += tax : bill;
		
		System.out.println("Total bill amount is : " + bill + " (including the tax)");
		
		
		
	}
}
