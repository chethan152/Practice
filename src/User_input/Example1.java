package User_input;
import java.util.Scanner;

public class Example1 {

	public static void main(String[] args) {
		//Object creation 
		Scanner sc=new Scanner(System.in);
		System.out.println("pls enter your name");
		//user input
		char name=sc.next().charAt(1);
		System.out.println("name :"+name);;

	}

}
