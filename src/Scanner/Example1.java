package Scanner;

import java.util.Scanner;

public class Example1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Pls eneter the size of an array: ");
		int size=sc.nextInt();
		//Creating an array of long type
		long a[]=new long[size];
		System.out.println("Pls enter the array elements: ");
		//Initializing array elements
		for(int index=0;index<=size-1;index++)
		{
			a[index]=sc.nextLong();
		}
		
		System.out.println("The array elements are: ");
		//Fetching array elements using for loop
		for(int index=0;index<=size-1;index++)
		{
			System.out.println(a[index]);
		}
		
	}
	

}

