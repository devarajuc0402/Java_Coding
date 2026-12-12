package geeksForGeeks;

import java.util.Stack;

public class RevStrUsingStack {

	public static void main(String[] args) {
		
		String s = "devarajuc";
		
		Stack<Character> st = new Stack<Character>();
		Stack<Character> res = new Stack<Character>();
		
		for(char c : s.toCharArray()) {
			st.add(c);
		}
		while(!st.isEmpty()) {
			res.add(st.pop());
		}
		
		System.out.println(st);
		System.out.println(res);
	}
}
