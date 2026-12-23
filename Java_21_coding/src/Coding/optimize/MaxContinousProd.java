package Coding.optimize;

import java.util.Arrays;

public class MaxContinousProd {

	public static void main(String[] args) {
		
		int[] arr = {2, 3, -2, 6};
//		int[] arr = {-2, 0, -1};
		System.out.println(Arrays.toString(arr));
		
		int max = Integer.MIN_VALUE;
		int sum = 0;
		for(int i=0;i<arr.length;i++) {
			
			int temp = arr[i];
			while(i<arr.length-1 && temp >= 0) {
				sum = sum + temp;
				i++;
				temp = arr[i];
			}
			if(sum > max) {
				max = sum;
				if(max < arr[arr.length-1]) {
					max = arr[arr.length-1];
				}
			}
		}
		
		System.out.println(sum);
		System.out.println(max);
	}
}
