package Coding.optimize;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemDupInArrSet {

	public static void main(String[] args) {
		
//		int[] arr = {1, 2, 3, 2, 4, 1, 5};
		int[] arr = {10, 10, 20, 20, 30, 30};
		System.out.println(Arrays.toString(arr));
		
		Set<Integer> set = new LinkedHashSet<Integer>();
		
		for(int i=0;i<arr.length;i++) {
			set.add(arr[i]);
		}
		
		System.out.println(set);
	}
}
