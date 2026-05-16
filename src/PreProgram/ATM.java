package PreProgram;


import java.util.Scanner;

public class ATM {
 
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("--------SBI ATM-------");
		int bal=0;
		
		while(true) {
			
		System.out.println("-------------------------------------------");
		System.out.println("1)A/c Details\n2)Deposit\n3)Withdraw\n4)Check Bal\n5)Exit");
		
		System.out.println(".................................");
		
		System.out.println("Enter choice");
		int choice=s.nextInt();
		
		switch(choice) {
		
		case 1:{
			System.out.println("A/c Holder Name: Smith");
			System.out.println("A/c Number: 56427983668");
			System.out.println("IFSC CODE :SBI00Y234");
			System.out.println("Branch: Jayanagar");
		}
		break;
		case 2: {
			System.out.println("Enter money to deposit");
			int deposit =s.nextInt();
			if(deposit > 0) {
			bal=bal+deposit;
			System.out.println("Deposit successfully..");
			}
			else {
				System.out.println("Invalid money...");
			}
		}
		break;
		case 3:{
			System.out.println("Enter money to withdraw");
			int withdraw =s.nextInt();
			 
			if(withdraw>0 && withdraw<=bal) {
				bal=bal-withdraw;
				System.out.println("Withdraw successfully...");
			}
			else {
				System.out.println("Invalid money");
			}
		}
		break;
		case 4:{
			System.out.println("Avl Bal: "+bal);
			
		}
		break;
		case 5: {
			System.out.println("Thank you...");
			System.exit(0);
		}
		break;
		default: System.out.println("Invalid choice");
		}
		
		}
		
	}
}
