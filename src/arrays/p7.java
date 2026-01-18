package arrays;

public class p7 {
	public static void main(String []args) {
		int arr[] = {1,2,3,4,5,6,7,8,9};
		int sum = 0;
		int n  = arr.length;
		for(int i=0;i<n;i++) {
			sum += arr[i];
		}
		float avg = (float)sum/n;
		System.out.println(avg);
	}
}
