package PreProgram;

import java.util.Scanner;

public class Switch_2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the first number");
		int a=sc.nextInt();
		System.out.println("Enter the second number");
		int b=sc.nextInt();
		System.out.println("Choose the operation:");
		System.out.println("1 Add");
		System.out.println("2 Sub");
		System.out.println("3 Mult");
		System.out.println("4 Div");
		int choice=sc.nextInt();
		//System.out.println("choice:"+choice);
		switch(choice)
		{
		case 1:
		{
			System.out.println("Sum="+(a+b));
			break;
		}
		case 2:
		{
			System.out.println("Sub="+(a-b));
			break;
		}
		case 3:
		{
			System.out.println("Mult="+(a*b));
			break;
		}
		case 4:
		{
			System.out.println("Div="+(a%b));
			break;
			
		}
		
		default:
		{
			System.out.println("Invalid choice");
		}
		}
		

	}

}
