package operators;

public class Six {
	public static void main(String []args) {
		String username = "Shivin";
		String password = "shivin123";
		boolean locked = true;
		int attempt = 2;
		
		Boolean res = (username == "Shivin" && password == "shivin123" && !locked);
		String result = res?"login":"login failed";
		attempt = res ? attempt + 1 : ((attempt > 0) ? attempt - 1 : 0) ;
		
		System.out.println(result);
		System.out.println("attempts left : "+attempt);
		
	}
}
