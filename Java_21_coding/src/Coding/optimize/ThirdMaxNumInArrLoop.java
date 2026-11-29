package Coding.optimize;

import java.util.Arrays;

public class ThirdMaxNumInArrLoop {

	public static void main(String[] args) {
		
//		int[] arr = {12, 5, 8, 25, 3, 18};
//		int[] arr = {10, 10, 10, 20, 20, 30};
//		int[] arr = {50, 40, 30, 20, 10};
//		int[] arr = {-10, -30, -20, -5, -40};
//		int[] arr = {10, 30, 20, 30, 10, 40};
//		int[] arr = {5, 15, 10, 20, 25, 18};
//		int[] arr = {10, 20, 10, 20, 10};
//		int[] arr = {
//			    Integer.MIN_VALUE, -10, 0, 10, 20
//			};
		int[] arr = {Integer.MIN_VALUE, 10, 30, 20, 30, 10, 40, Integer.MIN_VALUE};
		System.out.println(Arrays.toString(arr));
		
		int first = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		int third = Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			
			int temp = arr[i];
			if(first < temp) {
				third = second;
				second = first;
				first = temp;
			}
			else if(temp != second && first > temp && temp > second) {
				third = second;
				second = temp;
			}
			else if(temp != first && temp != second && temp != third && temp > third) {
				third = temp;
			}
		}
		
		System.out.println(first);
		System.out.println(second);
		System.out.println(third);
	}
}
