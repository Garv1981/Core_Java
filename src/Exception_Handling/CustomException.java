package Exception_Handling;
import java.util.Scanner;
public class CustomException {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		try {
			checkAge(age);
		}
		catch(InvaidAgeException e){
			System.out.println(e.getMessage());
		}
	}
	static void checkAge(int age) throws InvaidAgeException {
		if(age >= 18) {
			System.out.println("valid member");
		}else {
			throw new InvaidAgeException("not a valid age");
		}
	}
}
class InvaidAgeException extends Exception{
	String mssg;
	InvaidAgeException(String mssg){
		this.mssg = mssg;
	}
}
