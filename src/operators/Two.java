package operators;

public class Two {
	public static void main(String []args) {
		boolean f_customer = false;
		boolean premium_member = true;
		int shopping_amount = 5500;
		
		shopping_amount = (!f_customer && premium_member && shopping_amount >= 2000)?shopping_amount - 500:shopping_amount;
		System.out.println("Updated amount : "+shopping_amount);
	}
}
