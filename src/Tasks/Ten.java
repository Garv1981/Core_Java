package Tasks;

public class Ten {
	public static void main(String []args) {
		int speed_limit = 70;
		int speed = 80;
		boolean s_b_w = true;
		
		String res = (speed < speed_limit && s_b_w)?"safe driving":"fine! , pay 5000rs";
		System.out.println(res);
	}
}
