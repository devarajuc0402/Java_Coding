package Coding.optimize;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class AllPairSumSet {

	public static void main(String[] args) {
		
//		int[] arr = {2, 7, 11, 15, 3, 6, 4, 5};
//		int k = 9;
		int[] arr = {1, 5, 7, -1, 5};
		int k = 6;
		System.out.println("arr: "+Arrays.toString(arr));
		System.out.println("k: "+k);
		
		Set<Integer> set = new HashSet<Integer>();
		Set<String> res = new HashSet<String>();
		
		for(int i=0;i<arr.length;i++) {
			
			int temp = arr[i];
			
			set.add(temp);
		}
		
		for(int i=0;i<arr.length;i++) {
			
			int temp = arr[i];
			int comp = k - temp;
			
			if(set.contains(comp)) {				
				int first = Math.min(temp, comp);
				int second = Math.max(temp, comp);
				res.add("("+first+", "+second+")");
			}
		}
		
		System.out.println(set);
		System.out.println(res);
	}
}
