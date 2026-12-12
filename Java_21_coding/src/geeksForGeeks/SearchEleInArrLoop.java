package geeksForGeeks;

import java.util.Arrays;

public class SearchEleInArrLoop {

	public static void main(String[] args) {
		
//		int[] arr = {3, 5, 7, 2, 6, 10};
		int[] arr = {-1, 1, 5, 8};
//		int k = 7;
		int k = -2;
		System.out.println(Arrays.toString(arr));
		System.out.println("k: "+k);

		boolean b = checkElement(arr, k);

		System.out.println(b);
	}

	private static boolean checkElement(int[] arr, int k) {
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i] == k)
				return true;
		}
		return false;
	}
}
