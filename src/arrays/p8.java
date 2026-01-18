package arrays;

public class p8 {
	public static void main(String []args) {
	int arr[] = {1,2,3,4,5,6,7,8,9};
	int n  = arr.length;
	int target = 25;
	for(int i=0;i<n;i++) {
		if(arr[i] == target) {
			System.out.println("element found at index " + i);
			return;
		}
	}
	System.out.println("element not found");
}
	}
