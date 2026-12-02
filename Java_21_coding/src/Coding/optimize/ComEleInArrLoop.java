package Coding.optimize;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class ComEleInArrLoop {

	public static void main(String[] args) {
		
//		int[] arr1 = {1, 2, 3, 4, 5};
//		int[] arr2 = {3, 4, 5, 6, 7};
		int[] arr1 = {1, 2, 2, 3, 4};
		int[] arr2 = {2, 2, 4, 5};
		System.out.println("arr1: "+Arrays.toString(arr1));
		System.out.println("arr2: "+Arrays.toString(arr2));
		
		Set<Integer> set = new LinkedHashSet<Integer>();
		Set<Integer> res = new LinkedHashSet<Integer>();
		
		for(int i=0;i<arr1.length;i++) {
			set.add(arr1[i]);
		}
		
		for(int i=0;i<arr2.length;i++) {
			if(set.contains(arr2[i])) {
				res.add(arr2[i]);
			}
			set.add(arr1[i]);
		}
		
		System.out.println("set: "+set);
		System.out.println("res: "+res);
	}
}
