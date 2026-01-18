package decision_statements;

public class $7 {
	public static void main(String []args) {
		int balance = 54200;
		int amount = 540;
		
		if(balance >= amount && amount % 100 == 0) {
			System.out.println("allowed");
		}else {
			System.out.println("not allowed");
		}
	}
}
