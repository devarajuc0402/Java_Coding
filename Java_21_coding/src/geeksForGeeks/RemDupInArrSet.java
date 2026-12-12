package geeksForGeeks;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemDupInArrSet {

	public static void main(String[] args) {
		
//		int[] arr = {2, 2, 2, 2, 2};
//		int[] arr = {1, 2, 2, 3, 4, 4, 4, 5, 5};
		int[] arr = {1, 2, 3};
		System.out.println(Arrays.toString(arr));
		
		Set<Integer> set= new HashSet<Integer>();
		
		for(int i : arr) {
			set.add(i);
		}
		
		System.out.println(set);

	}
}
