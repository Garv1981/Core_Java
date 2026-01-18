package Tasks;

public class Two {
	public static void main(String []args) {
		float cart_value = 3500f;
		String membership = "premium";
		float discount = (float)0.20 * cart_value;
		
		boolean result = (cart_value > 3000 && membership == "premium");
		String res = result ? "20% discount applied on your cart value" : "discount not applicable";
		cart_value = result ? cart_value - discount : cart_value;
		
		System.out.println(res);
		System.out.println("total amount to pay : "+cart_value);
		
	}
}
