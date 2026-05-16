package PreProgram;

public class Reversestring {

	public static void main(String[] args) {
		String s="hello";
		String rev="";
		for(int i=s.length()-1;i>=0;i--)
		{
			char ch = s.charAt(i);
			rev=rev+ch;
		}
		System.out.println(rev);

	}

}
