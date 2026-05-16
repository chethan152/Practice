package PreProgram;

public class Sum_Factorial {

	public static void main(String[] args) {
		int n=451,sum=0;
		while(n>0)
		{
			int rem=n%10;
			//Find factorial of extracted digit
			int fact=1;
			for(int i=1;i<=rem;i++) 
			{
				fact=fact*i;
			}
			sum=sum+fact;
			System.out.println("Factorial of"+" "+rem+"->"+fact);
			n=n/10;
		}
		System.out.println("sum :"+sum);
	}
		

}
