package geeksForGeeks;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class GetCharInStrStream {

	public static void main(String[] args) {
		
//		String s = "Geeks";
//		int i = 2;
		String s = "GeeksForGeeks";
		int i = 5;
		
		List<Character> res = IntStream.range(0, s.length())
				.filter(j -> s.charAt(i) == s.charAt(j))
				.mapToObj(c -> s.charAt(i))
				.distinct()
				.collect(Collectors.toList());
	
		System.out.println(res);
	}
}
