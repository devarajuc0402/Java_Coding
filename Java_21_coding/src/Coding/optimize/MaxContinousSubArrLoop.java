package Coding.optimize;

import java.util.Arrays;

public class MaxContinousSubArrLoop {

	public static void main(String[] args) {
		
		int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		System.out.println(Arrays.toString(arr));
		
//		int sum = arr[0];
//		int curSum = arr[0];
//		for(int i=1;i<arr.length;i++) {
//			
//			int temp = arr[i];
//			curSum = Math.max(temp, curSum + temp);
//			System.out.println(temp);
//			sum = Math.max(sum, curSum);
//		}
//		System.out.println(sum);
		
		int sum = arr[0];
		int curSum = arr[0];
		
		int start = 0;
		int end = 0;
		int tempStart = 0;
		for(int i=1;i<arr.length;i++) {
			
			int temp = arr[i];
			if(temp > curSum + temp) {
				curSum = temp;
				tempStart = i;
			}
			else {
				curSum = curSum + temp;
			}
			
			if(curSum > sum) {
				sum = curSum;
				start = tempStart;
				end = i;
			}
		}
		for(int i=start;i<=end;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		System.out.println(sum);

	}
}
