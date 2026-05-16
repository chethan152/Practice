package ScannerandArray;
import java.util.Scanner;
public class Example2 {

	public static void main(String[] args) {
		// Creating an object for Scanner class
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array: ");
		int size=sc.nextInt();
		//Creating an array for float type
		float a[]=new float[size];
		System.out.println("Enter the elements of an array: ");
		//Initializing array elements
		for(int index=0;index<=size-1;index++)
		{
			a[index]=sc.nextFloat();
		}
		System.out.println("The array elements are: ");
		//Fetching array elements
		for(int index=0;index<=size-1;index++)
		{
			System.out.println(a[index]);
		}

	}

}
