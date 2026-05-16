package PreProgram;

public class extractalllastdigitsuntilbecomeszero {

	public static void main(String[] args) {
		int n=3296;
		while(n>0)
		{
		int rem=n%10;
		System.out.println("last digit: "+rem);
		n=n/10;
		System.out.println("print remaining digits: "+n);
		
	}
	}

}
