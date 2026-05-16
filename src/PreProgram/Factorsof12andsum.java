package PreProgram;

public class Factorsof12andsum {

	public static void main(String[] args) {
		int n=12;
		int sum=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				sum=sum+i;
			}
		}
		System.out.println("sum of factors of 12:"+sum);

	}

}

