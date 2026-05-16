package ScannerandArray;
import java.util.Scanner;

public class Example1 {

	public static void main(String[] args) {
		// Creating an object for Scanner class
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array: ");
		int size=sc.nextInt();
		//Creating an array for long type
		long a[]=new long[size];
		System.out.println("Enter the array elements:");
		//Initializing array elements
		for(int index=0;index<=size-1;index++)
		{
			a[index]=sc.nextLong();
		}
System.out.println("The array elements are: ");
for(int index=0;index<=size-1;index++)
{
	System.out.println(a[index]);
}
	}

}
