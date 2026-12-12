package geeksForGeeks;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CommonEleIn2ArrSet {

	public static void main(String[] args) {
		
//		String[] arr1 = {"Article", "for", "Geeks", "for", "Geeks"}; 
//		String[] arr2 = {"Article", "Geeks", "Geeks"};
		String[] arr1 = {"a", "b", "c", "d", "e", "f"};
		String[] arr2 = {"b", "d", "e", "h", "g", "c"};
		
		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr2));
		
		Set<String> set = new HashSet<String>();
		Set<String> res = new HashSet<String>();
		
		for(String i : arr1) {
			set.add(i);
		}
		for(String i : arr2) {
			if(set.contains(i))
				res.add(i);
		}
		System.out.println();
		
		System.out.println(set);
		System.out.println(res);
	}
}
