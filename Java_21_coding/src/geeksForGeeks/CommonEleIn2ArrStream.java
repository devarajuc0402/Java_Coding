package geeksForGeeks;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CommonEleIn2ArrStream {

	public static void main(String[] args) {
		
		String[] arr1 = {"Article", "for", "Geeks", "for", "Geeks"}; 
		String[] arr2 = {"Article", "Geeks", "Geeks"};
//		String[] arr1 = {"a", "b", "c", "d", "e", "f"};
//		String[] arr2 = {"b", "d", "e", "h", "g", "c"};
		
		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr2));
		
		List<String> res = Arrays.stream(arr1)
				.distinct()
				.flatMap(s -> Arrays.stream(arr2)
						.filter(s1 -> s.equals(s1))
						.distinct()
				)
				.collect(Collectors.toList());
		
		System.out.println(res);

	}
}
