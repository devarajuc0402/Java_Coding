package Coding.optimize;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class IntersectionArrSet {

	public static void main(String[] args) {
		
		int[] arr1 = {10, 20, 30, 40, 50};
		int[] arr2 = {30, 40, 40, 60, 70};
		System.out.println("arr1: "+Arrays.toString(arr1));
		System.out.println("arr2: "+Arrays.toString(arr2));
		
		Set<Integer> set = new HashSet<Integer>();
		Set<Integer> res = new LinkedHashSet<Integer>();
		
		for(int i : arr1) {
			set.add(i);
		}
		for(int i : arr2) {
			if(set.contains(i)) {
				res.add(i);
			}
		}
		
		System.out.println(set);
		System.out.println(res);
	}
}
