package PreProgram;

public class Palindrome {

	public static void main(String[] args) {
		int n=121,rev=0;
		int temp=n;
		while(n>0)
		{
			int rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
         
		if(temp==rev)
		System.out.println("Given no is a Palindrome no");
		else
			System.out.println("Given no is not a Palindrome no");
	}

}
