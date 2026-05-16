package PreProgram;

import java.util.Scanner;

public class Even_range {

	public static void main(String[] args) {
		//Scanner sc=new Scanner(System.in);
		//System.out.println("Enter the limit:");
		//int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<=10;i++)
		{
			if(i%2==0)
			{
				sum=sum+i;
			}
		}
		System.out.println("sum of even nos="+sum);
	}

	
}
