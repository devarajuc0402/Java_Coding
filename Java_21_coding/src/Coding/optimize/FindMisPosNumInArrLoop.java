package Coding.optimize;

import java.util.Arrays;

public class FindMisPosNumInArrLoop {

	public static void main(String[] args) {
		
//		int[] arr = {3, 4, -1, 1};
//		int[] arr = {1, 2, 0};
		int[] arr = {7, 8, 9, 11, 12};
//		int[] arr = {1, 2, 3, 4, 5};
		System.out.println(Arrays.toString(arr));
		
		int[] res = new int[arr.length + 2];
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i] > 0 && arr[i] < res.length) {
				res[arr[i]] = 1;
			}
		}
		
		int miss = 0;
		for(int i=1;i<res.length;i++) {
			
			int temp = res[i];
			if(temp == 0) {
				miss = i;
				break;
			}
		}
		
		System.out.println(Arrays.toString(res));
		System.out.println(miss);
	}
}
