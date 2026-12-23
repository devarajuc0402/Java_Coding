package Coding.optimize;

import java.util.Arrays;

public class MaxContinousProd1 {

	public static void main(String[] args) {
		
		int[] arr = {2, 3, -2, 6};
//		int[] arr = {-2, 0, -1};
		System.out.println(Arrays.toString(arr));
		
		int max = arr[0];
		int min = arr[0];
		int sum = arr[0];
		for(int i=1;i<arr.length;i++) {
			
			int temp = arr[i];
			if(temp < 0) {
				int swap = max;
				max = min;
				min = swap;
			}
			
			max = Math.max(temp, max * temp);
			min = Math.min(temp, min * temp);
			
			sum = Math.max(sum, max);
		}
		
		System.out.println(max);
		System.out.println(min);
		System.out.println(sum);
	}
}
