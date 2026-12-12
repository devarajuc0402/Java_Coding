package geeksForGeeks;

import java.util.Arrays;

public class SortStr {

	public static void main(String[] args) {
		
//		String s = "Java";
		String s = "GeeksForGeeks";
		System.out.println(s);
		
		char[] ch = s.toLowerCase().toCharArray();
		Arrays.sort(ch);
		
		String res = new String(ch);
		System.out.println(res);
	}
}
