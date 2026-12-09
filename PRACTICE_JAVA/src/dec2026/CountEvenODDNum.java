package dec2026;

public class CountEvenODDNum {

	
	
	public static void counrEvenOdd(int[] arr) {
		int even=0;
		int odd=0;
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]%2==0) {
				even++;
				
			}else {
				odd++;
			}
		}
		System.out.println("Even ="+even+ "   Odd ="+odd);
	}
	
	public static void main(String[] args) {
		int[] arr = {12, 7, 5, 8, 10, 3, 15, 20, 6};
		counrEvenOdd(arr);
		
	}
}
