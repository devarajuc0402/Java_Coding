package Coding.optimize;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class Unioin2ArrSet {

	public static void main(String[] args) {
		
		int[] arr1 = {1, 2, 3, 4};
		int[] arr2 = {3, 4, 5, 6};
		System.out.println("arr1: "+Arrays.toString(arr1));
		System.out.println("arr2: "+Arrays.toString(arr2));
		
		Set<Integer> set = new LinkedHashSet<Integer>();
		
		for(int i : arr1) {
			set.add(i);
		}
		for(int i : arr2) {
			set.add(i);
		}
		
		System.out.println(set);
	}
}
