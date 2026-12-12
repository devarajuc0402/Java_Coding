package geeksForGeeks;

public class ReplaceCharAtIndex {

	public static void main(String[] args) {
		
		String s = "Geeks Gor Geeks"; //Output: Geeks For Geeks
		int i = 6;
		char ch = 'F';
//		String s = "Geeks"; //Output: geeks
//		int i = 0;
//		char ch = 'g';
		System.out.println(s);
		System.out.println(s.charAt(i));
		
		String res = s.substring(0, i)
				+ ch
				+ s.substring(i+1, s.length());
		
//		StringBuffer res = new StringBuffer(s);
//		res.setCharAt(i, ch);
		
		System.out.println(res);
		
	}
}
