package PreProgram;

import java.util.Scanner;

public class Nested_if {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the weight");
		int weight=sc.nextInt();
		System.out.println("Enter the blood group");
		char BG=sc.next().charAt(0);
		if(weight>50)
		{
			if(BG=='O')
			{
				System.out.println("Person is eligible for donate blood");
			}
			else
			{
				System.out.println("Person is not eligible for donate blood");
			}
			
		}

		
     }

}
