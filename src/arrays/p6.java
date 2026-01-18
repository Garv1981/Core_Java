package arrays;

public class p6 {
	public static void  main(String []args) {
		int []arr = {2,-4,5,7,-8};
		int n = arr.length;
		
		for(int i=0;i<n;i++) {
			if(arr[i] < 0) {
				arr[i] = 0;
			}
		}
		
		for(int i=0 ;i < n ; i ++) {
			System.out.println(arr[i]);
		}
	}
}
