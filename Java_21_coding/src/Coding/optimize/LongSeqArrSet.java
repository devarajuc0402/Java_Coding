package Coding.optimize;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LongSeqArrSet {

	public static void main(String[] args) {
		
		int[] arr = {100, 4, 200, 1, 3, 2};
//		int[] arr = {10, 5, 12, 3, 55, 4, 11, 2};
//		int[] arr = {1, 2, 3, 4, 5};
//		int[] arr = {10, 20, 30, 40, 50};
//		int[] arr = {50, 51, 52, 53, 100};
		System.out.println(Arrays.toString(arr));
		
		Set<Integer> set = new HashSet<Integer>();
		Set<Integer> res = new HashSet<Integer>();
		
		for(int i : arr) {
			set.add(i);
		}
		
		int count = 1;
		
		for(int i : set) {
			
			count = i;
			while(set.contains(count+1)) {
				res.add(count);
				count++;
			}
		}
		res.add(count);
		
		System.out.println(set);
		System.out.println(res);
	}
}
