package Coding.optimize;

import java.util.Arrays;
import java.util.OptionalInt;

public class FreqNumInArrLoop {

	public static void main(String[] args) {
		
		int[] arr = {1, 2, 3, 2, 4, 1, 2, 5};
		System.out.println(Arrays.toString(arr));
		
		OptionalInt max = Arrays.stream(arr)
				.max();
		System.out.println(max);
		
		int[] res = new int[max.getAsInt()+1];
		
		for(int i=0;i<arr.length;i++) {
			res[arr[i]]++;
		}
		System.out.println(Arrays.toString(res));
		
		for(int i=0;i<res.length;i++) {
			if(res[i] > 0) {
				System.out.println(i+"="+res[i]);	
			}
		}
		
	}
}
