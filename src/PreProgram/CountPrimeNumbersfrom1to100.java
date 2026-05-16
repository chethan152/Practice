package PreProgram;

public class CountPrimeNumbersfrom1to100 {

	public static void main(String[] args) {
		
		int prime=0;
		for(int n1=1;n1<=100;n1++)
		{
		int n=n1;
		int c=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)  //5%1==0   5%5==0
			{
				c++;
			}
		}
		
		if(c==2)
		{
			System.out.println(n);
			prime++;
		}
	}	
		System.out.println("Prime no's from 1 to 100: "+prime);

	}

}
