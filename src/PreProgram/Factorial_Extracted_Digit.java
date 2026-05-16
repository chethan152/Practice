package PreProgram;

public class Factorial_Extracted_Digit {

	public static void main(String[] args) {
		int n=451;
		while(n>0)
		{
			int rem=n%10;
			//Find factorial of extracted digit
			int fact=1;
			for(int i=1;i<=rem;i++) 
			{
				fact=fact*i;
			}
			System.out.println("Factorial of"+" "+rem+"->"+fact);
			n=n/10;
		}
         
	}

}
