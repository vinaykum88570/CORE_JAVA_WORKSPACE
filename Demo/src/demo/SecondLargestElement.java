package demo;

public class SecondLargestElement {

	private static int secondLargest(int[] arr) {

		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		
		for (int num : arr) {
		   // If current number is greater than the largest
			if(num>largest) {
				secondLargest=largest;
				largest=num;
			}
			
			else if(num > secondLargest && num != largest) {
				secondLargest = num;
			}
		}
			
			if(secondLargest == Integer.MIN_VALUE) {
				return -1;
			}
		
		return secondLargest;
	}
	
	public static void main(String[] args) {
		   int [] arr = {10, 5, 20, 8};
//        int [] arr = {7, 7, 7};
        // int [] arr = {4,9};
        int secondLargest = secondLargest(arr);
        System.out.println(secondLargest);
	}

	
}
