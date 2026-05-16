package PreProgram;

import java.util.Scanner;

public class input_integer {

	public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   System.out.println("Enter month number(1-12): ");
	   int month=sc.nextInt();
	   if(month==1)
	   {
		   System.out.println("Jan");
	   }
	   else if(month==2)
	   {
		   System.out.println("feb");
	   }
	   else if(month==3)
	   {
		   System.out.println("mar");
	   }
	   else if(month==4)
	   {
		   System.out.println("apr");
	   }
	   else if(month==5)
	   {
		   System.out.println("may");
	   }
	   else if(month==6)
	   {
		   System.out.println("june");
	   }
	   else if(month==7)
	   {
		   System.out.println("july");
	   }
	   else if(month==8)
	   {
		   System.out.println("aug");
	   }
	   else if(month==9)
	   {
		   System.out.println("sep");
	   }
	   else if(month==10)
	   {
		   System.out.println("oct");
	   }
	   else if(month==11)
	   {
		   System.out.println("nov");
	   }
	   else if(month==12)
	   {
		   System.out.println("dec");
	   }
	   else
	   {
		   System.out.println("Invalid month");
	   }

	}

}
