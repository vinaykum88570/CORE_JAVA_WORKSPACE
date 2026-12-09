package dec2026;

public class CountNumberOccurance {

	public static void countNumberOccurance(int[] arr,int target) {
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target) {
				count++;
			}
		}
		System.out.println("Count ="+count);
	}
	
	public static void findDuplicateElement(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println("Duplicate Number Is :="+ arr[i]);
				}
			}
		}
	}
	
	public static void findLargestElement(int[] arr) {
		int largest= arr[0];
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>largest) {
					largest=arr[i];
				}
			}
		}
		System.out.println(largest);
	}
	
	public static void main(String[] args) {
		int[] arr = {12, 7, 10, 5, 8, 10, 3, 15, 20, 6, 5};
		int target = 10;
		
//		countNumberOccurance(arr,target);
//		findDuplicateElement(arr);
		findLargestElement(arr);
	}

}
