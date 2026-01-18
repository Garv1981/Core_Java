package methods;

public class p4 {
	public static float one(float a) {
		float ans = 0.30f * a;
		a+=ans;
		return a;
	}
	public static float one(float a , float b) {
		a += 0.30f * a;
		b += 0.30f * b;
		return a+b;
		
	}
	public static void main(String []args) {
		float first = 2500;
		float second = 5500;
		
		float ans1 = one(first);
		float ans2 = one(first , second);
		
		System.out.println(ans1);
		System.out.println(ans2);
	}
}
