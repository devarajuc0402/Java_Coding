package Coding.optimize;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class PairDiffArr {

	public static void main(String[] args) {
		
		int[] arr = {5, 20, 3, 2, 50, 80};
		int k = 78;
		System.out.println("arr: "+Arrays.toString(arr));
		System.out.println("difference: "+k);
		
		Set<Integer> set = new HashSet<Integer>();
		
		String res = "Pair not found";
		for(int i : arr) {
			
			int temp1 = i - k;
			
			if(set.contains(temp1)) {
				res = i+", "+(i-k);
				break;
			}
			set.add(i);
		}
		
		System.out.println(set);
		System.out.println(res);
	}
}
