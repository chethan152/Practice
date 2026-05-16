package JAN28;

import java.util.Scanner;

public class ATM_Bank {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("---Bank ATM-------");
		int bal=0;
		while(true)
		{
			System.out.println("-------------------");
			System.out.println("1)A/C details\n2)Deposit\n3)Withdraw\n4)Check Balance\n5)Exit");
			System.out.println("Enter the choice:");
			int choice=sc.nextInt();
			switch(choice)
			{
			case 1:
			{
				System.out.println("A/c Holder name: chethan");
				System.out.println("A/c number: 78685769857695");
				System.out.println("IFSC CODE: ICICI0005354545");
				System.out.println("Branch: OAR");
			}
			break;
			case 2:
			{
				System.out.println("Enter the money to deposit");
				int dep=sc.nextInt();
				if(dep>0)
				{
					bal=bal+dep;
					System.out.println("Money deposited successfully");
				}
				else
				{
					System.out.println("Invalid amount");
				}
			}
				break;
				case 3:
				{
					System.out.println("Enter the money to withdraw");
					int wd=sc.nextInt();
					if(wd>0 && wd<=bal)
					{
						bal=bal-wd;
						System.out.println("Money withdrawn successfully");
					}
					else
					{
						System.out.println("Invalid amount");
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
			default: 
			{
				System.out.println("Enter the correct data");
				System.exit(0);
			}
				
			
			}

		}

	}
}
