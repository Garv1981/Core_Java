package practice;

public class Shopping {
	String productName;
	int price;
	int discount;
	int quantity;
	
	Shopping setProductName(String name) {
		this.productName = name;
		return this;
	}
	Shopping setPrice(int price) {
		this.price = price;
		return this;
	}
	Shopping setDiscount(int discount) {
		this.discount = discount;
		return this;
	}
	Shopping setQuantity(int quantity) {
		this.quantity = quantity;
		return this;
	}
	
	void showDetails() {
		System.out.println(productName);
		System.out.println(price);
		System.out.println(discount+"%");
		System.out.println(quantity);
	}
}
