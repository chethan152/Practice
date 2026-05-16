package PreProgram;

public class Neon_no {

	public static void main(String[] args) {
		int n=10,sq=100,sum=0;
		while(sq>0)
		{
			int rem = sq%10;
			sum=sum+rem;
			sq=sq/10;
		}
		System.out.println(n+"->"+sum);
		if(n==sum)
			System.out.println("Neon no");
		else
			System.out.println("Not a neon no");
	}

	
}
