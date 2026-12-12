package Coding.optimize;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LeaderInArrFromRightMax {

	public static void main(String[] args) {
		
		int[] arr = {16, 17, 4, 3, 5, 2};
//		int[] arr = {10, 9, 8, 7, 6};
		System.out.println(Arrays.toString(arr));
		
//		int max = Integer.MIN_VALUE;
//		String res = "";
//		
//		for(int i=arr.length-1;i>=0;i--) {
//			
//			int temp = arr[i];
//			if(max < temp) {
//				max = temp;
//				res = max +" "+ res;
//			}
//		}
//		System.out.println(res);
		
//		int max = Integer.MIN_VALUE;
//		StringBuilder res = new StringBuilder();
//		for (int i = arr.length - 1; i >= 0; i--) {
//			int temp = arr[i];
//			if (temp >= max) {
//				max = temp;
//				res.insert(0, max + " ");
//			}
//		}
//		System.out.println(res.toString().trim());
		
		int max = Integer.MIN_VALUE;
		List<Integer> list = new ArrayList<Integer>();
		for (int i = arr.length - 1; i >= 0; i--) {
			int temp = arr[i];
			if (temp >= max) {
				max = temp;
				list.add(max);
			}
		}
		Collections.reverse(list);
		System.out.println(list);
	}
}
