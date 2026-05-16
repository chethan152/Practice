package PreProgram;

public class Extract_All_Digits {

	public static void main(String[] args) {
		int n=6547547;
		while(n>0)
		{
		int rem = n%10;
		System.out.println(rem);
		n=n/10;
		}

	}

}
