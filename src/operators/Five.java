package operators;

public class Five {
	public static void main(String []args) {
		int quantity = 20;
		boolean fast_moving = true;
		boolean discontinued = false;
		
		String res = (fast_moving && quantity < 10 && !discontinued)?"reorder":"no need to order";
		quantity= (fast_moving && quantity < 10 && discontinued)?quantity+100:quantity;
		
		System.out.println(res);
		System.out.println("updated quantity : "+quantity);
		
	};
	
}
