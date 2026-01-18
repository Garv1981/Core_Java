package Exception_Handling;

public class BankAccount {
	public static void main(String []args) {
		try {
			checkBalance(1000,5000);
		}
		catch(InsufficientBalanceException e){
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("thankyou for trusting our bank");
		}
	}
	static void checkBalance(int balance , int amount) throws InsufficientBalanceException{
		if(amount < balance) {
			System.out.println("yes you can withdraw");
		}else {
			throw new InsufficientBalanceException("insufficient balance");
		}
		
	}
}
class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String mssg){
		super(mssg);
	}
}
