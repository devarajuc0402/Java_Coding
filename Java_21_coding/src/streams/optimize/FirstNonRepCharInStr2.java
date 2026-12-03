package streams.optimize;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.stream.Collectors;

public class FirstNonRepCharInStr2 {

	public static void main(String[] args) {
		
		String s = "character";
		System.out.println(s);
		
		Optional<Entry<Character, Long>> res = s.chars()
				.mapToObj(c -> (char)c)
				.collect(Collectors.groupingBy(
						c -> c,
						LinkedHashMap::new,
						Collectors.counting()
				))
				.entrySet()
				.stream()
				.sorted(Map.Entry.comparingByValue())
				.findFirst();
		
		System.out.println(res);
	}
}
