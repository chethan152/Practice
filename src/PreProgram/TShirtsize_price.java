package PreProgram;

import java.util.Scanner;

public class TShirtsize_price {

	public static void main(String[] args) {
		char size='s';
		int price = 900;
		if(size=='s' && price<=900)
		{
			System.out.println("Eligible to buy");
			
		}
		else
		{
			System.out.println("Not eligible to buy");
		}
 
		char size1='l';
		int price1=800;
		if(size1=='l' && price1<=700)
		{
			System.out.println("Eligible to buy");
		}
		else
		{
			System.out.println("Not eligible to buy");
		}
	}

}
