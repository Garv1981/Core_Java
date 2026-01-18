package practice;

public class Customer {
	
	public static void main(String []args) {
		Shopping sh = new Shopping().setProductName("Laptop").setPrice(50000).setDiscount(30).setQuantity(2);
		sh.showDetails();
	}
}
