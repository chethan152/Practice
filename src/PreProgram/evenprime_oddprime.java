package PreProgram;

public class evenprime_oddprime {

	public static void main(String[] args) {
		
		int n=2;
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
		}
	}	

	}


