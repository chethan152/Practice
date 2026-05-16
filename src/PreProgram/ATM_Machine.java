package PreProgram;

import java.util.Scanner;

public class ATM_Machine {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("---------SBI ATM----------");
		int bal=0;
		while(true)
		{
			System.out.println("------------------");
			System.out.println("1)A/C Details\n2)Deposit\n3)Withdraw\n4)Check Balance\n5)Exit");
			System.out.println("------------------");
			System.out.println("Enter the choice");
			int choice = sc.nextInt();
			
			switch(choice)
			{
			case 1:
			{
				System.out.println("A/C holder name:   Chethan");
				System.out.println("A/C Number:  657746874686584");
				System.out.println("IFSC Code:   SBI0000Y77");
				System.out.println("Branch:    OAR");
				break;
			}
			
			case 2:
			{
				System.out.println("Enter money to deposit");
				int deposit = sc.nextInt();
				if(deposit>0)
				{
					bal=bal+deposit;
					System.out.println("Money deposited successfully");
				}
				else
				{
					System.out.println("Invalid money");
					
				}
				
			}
			break;
			case 3:
			{
				System.out.println("Enter money to withdraw");
				int withdraw = sc.nextInt();
				if(withdraw>0 && withdraw<=bal)
				{
					bal=bal-withdraw;
					System.out.println("Money withdrawn successfully");
				}
				else
				{
					System.out.println("Invalid money");
					
				}
				
			}
			break;
			
			case 4:
			{
				System.out.println("Check available balance: "+bal);
				
			}
			break;
			case 5:
			{
				System.out.println("Thank you");
				System.exit(0);
				
			}
			break;
			default: System.out.println("Invalid choice");
			}
		}
		

	}

}
