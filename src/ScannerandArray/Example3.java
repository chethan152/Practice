package ScannerandArray;
import java.util.Scanner;
public class Example3 {

	public static void main(String[] args) {
		//Creating an object for Scanner class
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array: ");
		int size=sc.nextInt();
		//Creating an array for char type
		char a[]=new char[size];
		System.out.println("Enter the elements of an array: ");
		//Initializing array elements
		for(int index=0;index<=size-1;index++)
		{
			a[index]=sc.next().charAt(1);
		}

		System.out.println("The array elements are: ");
		for(int index=0;index<=size-1;index++)
		{
			System.out.println(a[index]);
		}
	}

}
