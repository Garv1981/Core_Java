package operators;

public class Solution {
	public static void main(String []args) {
	int balance = 250;
	int withdraw_amount = 50;
	boolean active = false;
	
	String res = ((balance > 0 && active == true)?"withdrwal allowed":"denied");
	balance = active == true?balance -= withdraw_amount:balance;
	System.out.println(res);
	System.out.println("updated balance : " + balance);
	
}
	}
