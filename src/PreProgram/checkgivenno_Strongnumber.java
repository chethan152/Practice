package PreProgram;

public class checkgivenno_Strongnumber {

	public static void main(String[] args) {
	   int n=145,sum=0;
	   int temp=n;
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
		   System.out.println(rem+"->"+fact);
		   n=n/10;
	   }
	   System.out.println("sum :"+sum);
	   
            if(temp==sum)
            	System.out.println("Strong no");
            else
            	System.out.println("Not a strong no");
	}

}
