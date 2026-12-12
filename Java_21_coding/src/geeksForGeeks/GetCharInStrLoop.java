package geeksForGeeks;

public class GetCharInStrLoop {

	public static void main(String[] args) {
		
//		String s = "Geeks";
//		int i = 2;
		String s = "GeeksForGeeks";
		int i = 5;
		
		System.out.println(s);
		
		char c = checkChar(s, i);
		System.out.println(c);
	}

	private static char checkChar(String s, int c) {
		
		if(c < s.length())
			return s.charAt(c);
		
		return '\0';
		
	}
}
