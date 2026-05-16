package PreProgram;

import java.util.Scanner;

public class Nestedif_even_odd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=sc.nextInt();
		if(a%2==0)
		{
			if(a%6==0)
			{
				System.out.println("The entered number is even and it  is divisible by 6");
			}
		    else
		    {
		    	System.out.println("The entered number is even and it is not divisible by 6");
		    }

	    }
		else if(a%2!=0 && a%3==0)
		{
			System.out.println("The entered number is odd and it is divisible by 3");
			
		}
		else
		{
			System.out.println("The entered number is odd and it is not divisible by 3");	
		}

}
}
