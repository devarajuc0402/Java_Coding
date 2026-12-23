package Coding.optimize;

import java.util.Arrays;

public class MaxContinousProd {

	public static void main(String[] args) {
		
//		int[] arr = {2, 3, -2, 6};
//		int[] arr = {-2, 0, -1};
		int[] arr = {2, 3, 0, 4, 5};
		System.out.println(Arrays.toString(arr));
		
		int max = Integer.MIN_VALUE;
		int sum = 1;
		for(int i=0;i<arr.length;i++) {
			
			int temp = 1;
			while(i<arr.length-1 && arr[i] > 0 && temp > 0) {
				sum = sum * arr[i];
				i++;
				temp = arr[i];
			}
			if(i == arr.length-1) {
				sum = sum * temp;
			}
			if(sum > max) {
				max = sum;
				if(max < arr[arr.length-1]) {
					max = arr[arr.length-1];
				}
			}
			if(arr[i] == 0) {
				sum = 1;
			}
		}
		
		System.out.println(sum);
		System.out.println(max);
	}
}
