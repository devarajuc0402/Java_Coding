package Coding.optimize;

import java.util.Arrays;

public class MaxDiffInArrLoop {

	public static void main(String[] args) {
		
		int[] arr = {2, 3, 10, 6, 4, 8, 1};
//		int[] arr = {7, 9, 5, 6, 3, 2};
		System.out.println(Arrays.toString(arr));
		
		int min = Integer.MAX_VALUE;
		int max = Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			
			int temp = arr[i];
			if(temp > max) {
				max = temp;
			}
			if(temp < min) {
				min = temp;
			}
		}
		
		System.out.println(max);
		System.out.println(min);
	}
}
