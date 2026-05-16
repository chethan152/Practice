package PreProgram;

public class Reverse_Givenno {

	public static void main(String[] args) {
		int n=123,rev=0;
		while(n>0)
		{
			for(int i=1;i<=n;i++)
			{
				int rem=n%10;
				rev=rev*10+rem;
				n=n/10;
				
			}
			
		}
		System.out.println(rev);
		
	}

}
