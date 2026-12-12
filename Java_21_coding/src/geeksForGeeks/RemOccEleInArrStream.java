package geeksForGeeks;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemOccEleInArrStream {

	public static void main(String[] args) {
		
//		int[] arr = {3, 9, 2, 3, 1, 7, 2, 3, 5};
//		int k = 3;
		int[] arr = {10, 20, 10, 30, 50, 10};
		int k = 10;

		System.out.println(Arrays.toString(arr));
		System.out.println("k: "+k);
		
//		for(int i : arr) {
//			if(i != k) {
//				System.out.print(i+" ");
//			}
//		}
//		System.out.println();
		
		List<Integer> res = Arrays.stream(arr)
				.boxed()
				.filter(i -> i != k)
				.collect(Collectors.toList());
		
		System.out.println(res);
	}
}
