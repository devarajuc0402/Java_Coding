package geeksForGeeks;

public class Swap2CharLoop {

	public static void main(String[] args) {
		
		String s = "Java"; //Output: aJav
//		String s = "GeeksForGeeks"; //Output: eGkeFsroeGkes 
		System.out.println(s);
		
		char[] ch = s.toCharArray();
		for(int i=0;i<ch.length-1;i+=2) {
			char a = ch[i];
			char b = ch[i+1];
			ch[i] = b;
			ch[i+1] = a;
		}
		
		String res = new String(ch);
		System.out.println(res);
	}
}
