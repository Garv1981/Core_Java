package Tasks;

public class Seven {
	public static void main(String []args) {
		float ticket_price = 250f;
		int age = 70;
		
		float discount = (float)0.30*ticket_price;
		ticket_price = (age < 12 || age > 60)?ticket_price - discount:ticket_price;
		
		System.out.println("final ticket price : "+ticket_price);
	}
}
