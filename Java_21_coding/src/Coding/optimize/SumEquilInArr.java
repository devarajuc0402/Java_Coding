package Coding.optimize;

import java.util.Arrays;

public class SumEquilInArr {

	public static void main(String[] args) {
		
//		int[] arr = {-7, 1, 5, 2, -4, 3, 0};
		int[] arr = {1, 2, 3};
		int mid = arr.length/2;
		System.out.println(Arrays.toString(arr));
		System.out.println("mid: "+mid);
		
		int leftSum = 0;
		int rightSum = 0;
		for(int i=0;i<arr.length;i++) {
			
			int temp = arr[i];
			if(i < mid) {
				leftSum = leftSum + temp;
			} 
			else {
				rightSum = rightSum + temp;
			}
		}
		
		System.out.println(leftSum);
		System.out.println(rightSum);
		
		if(Math.abs(rightSum) == Math.abs(leftSum)) {
			System.out.println(arr[mid]);
		}
		else {
			System.out.println("No equilibrium index found");
		}
	}
}
