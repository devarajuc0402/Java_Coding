package Coding.optimize;

import java.util.Arrays;

public class MaxPaiSumLoop {

	public static void main(String[] args) {
		
		int[] arr = {10, 20, 5, 40, 30};
//		int[] arr = {5, 5, 10, 20, 20};
		System.out.println(Arrays.toString(arr));
		
		int first = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			
			int temp = arr[i];
			
			if(first < temp) {
				second = first;
				first = temp;
			}
			else if(temp != second && first != temp && temp > second) {
				second = temp;
			}
		}
		
		System.out.println(first);
		System.out.println(second);
		System.out.println(first+second);
	}
}
