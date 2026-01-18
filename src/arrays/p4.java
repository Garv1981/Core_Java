package arrays;

public class p4 {
	public static void  main(String []args) {
		int []arr = {51,21,39,4,25,61,77,80,19};
		int n = arr.length;
		int largest = arr[0];
		int smallest = arr[0];
		for(int i=1;i<n;i++) {
			if(smallest > arr[i]) {
				smallest = arr[i];
			}
			if(largest < arr[i]) {
				largest = arr[i];
			}
		}
		System.out.println(largest);
		System.out.println(smallest);
	}
}
