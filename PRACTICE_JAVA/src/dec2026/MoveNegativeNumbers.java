package dec2026;

import java.util.HashMap;
import java.util.HashSet;

public class MoveNegativeNumbers {

	public static void moveNegativeElements(int[] arr) {
		int[] newArr = new int[arr.length];
		int index=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>0) {
				newArr[index]=arr[i];
				index++;
			}
		}
		for (int i : newArr) {
			System.out.println(i);
		}
	}
	
	public static void removeDuplicate(int[] arr) {
		
		HashSet<Integer> set = new HashSet<Integer>();
		
		for (Integer i : arr) {
			set.add(i);
		}
		
		for (Integer s : set) {
			System.out.println(s);
		}
	}
	
	public static void main(String[] args) {
		int[] arr = {12, -7, 10, 5, -8, 10, 3, 15, -20, 6, 5 ,3};
//		moveNegativeElements(arr);
		removeDuplicate(arr);
	}

}
