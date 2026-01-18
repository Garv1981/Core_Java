package operators;

public class Four {
	public static void main(String []args) {
		int penality = 0;
		int speed = 50;
		int speed_limit = 40;
		boolean e_s_v = true;
		
		String res = ((speed < speed_limit) || e_s_v)?"no fine":"fine is applicalbe";
		
		
		penality = (res == "no fine") ? 0 : penality + 1000;
		
		System.out.println(res);
		System.out.println("penality amount is : " + penality);
		
	}
}
