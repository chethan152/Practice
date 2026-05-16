package PreProgram;

public class Even_digit {

	public static void main(String[] args) {
		int n=47778;
		while(n>0)
		{
			int rem = n%10;
			if(rem%2==0)
			System.out.println(rem);
			n=n/10;
		}	
		
		

	}

}
