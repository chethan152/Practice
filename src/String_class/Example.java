package String_class;

public class Example {

	public static void main(String[] args) {
		String s="chethan";
		System.out.println(s.length());
		
		for(int i=0;i<=s.length()-1;i++)
		{
			System.out.println(s.charAt(i));
		}
		System.out.println("***********");
		for(int i=s.length()-1;i>=0;i--)
		{
			System.out.println(s.charAt(i));
		}
	}
	

}
