package geeksForGeeks;

import java.util.Arrays;

public class SearchEleInArrLoop1 {

	public static void main(String[] args) {
		
//		int[] arr = {3, 5, 7, 2, 6, 10};
		int[] arr = {-1, 1, 5, 8};
//		int k = 7;
		int k = -2;
		System.out.println(Arrays.toString(arr));
		System.out.println("k: "+k);
		
		boolean res = Arrays.stream(arr)
				.anyMatch(i -> i == k);
		
		System.out.println(res);
	}
}
