package User_input;
import java.util.Scanner;

public class Example2 {

	public static void main(String[] args) {
		//object creation
		Scanner sc=new Scanner(System.in);
		
	    
	    System.out.println("pls enter your name");
	    String c=sc.nextLine();
	    System.out.println("name: "+c);
	    System.out.println("pls enter your name");
	    char d=sc.next().charAt(0);
	    System.out.println("name: "+d);
	    
	}

}


