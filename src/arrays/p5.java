package arrays;

public class p5 {
	public static void  main(String []args) {
		int []arr = {1,2,3,4,5,6,7,8,9};
		int n = arr.length;
		int even = 0;
		int odd = 0;
		int sum1=0;
		int sum = 0;
		for(int i=0;i<n;i++) {
			if(arr[i] % 2 == 0) {
				even++;
				sum += arr[i];
			}
			else {
				odd++;
				sum1+=arr[i];
			}
		}
		System.out.println(even);
		System.out.println(odd);
		System.out.println(sum);
		System.out.println(sum1);
	}
}
