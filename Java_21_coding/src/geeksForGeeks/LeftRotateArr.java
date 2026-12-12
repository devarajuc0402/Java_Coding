package geeksForGeeks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LeftRotateArr {

	public static void main(String[] args) {
		
//		int[] arr = {1, 2, 3, 4, 5, 6, 7};
//		int d = 2;
		int[] arr = {10, 20, 30, 40, 50};
		int d = 3;
		System.out.println(Arrays.toString(arr));
		System.out.println("d: "+d);
		
		List<Integer> list = new ArrayList<Integer>();
		
		for(int i=d;i<arr.length;i++) {
			list.add(arr[i]);
		}
		for(int i=0;i<d;i++) {
			list.add(arr[i]);
		}
		
		System.out.println(list);
	}
}
