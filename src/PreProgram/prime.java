package PreProgram;

public class prime {

	public static void main(String[] args) {
		
	
		
			int n=5;
			int c=0;
			for(int i=1;i<=n;i++)
			{
				if(n%i==0)  //5%1==0   5%5==0
				{
					c++;
				}
			}
			System.out.println(c);
			if(c==2)
			{
				System.out.println(n+":prime");
			}
			else
			{
				System.out.println(n+":not a prime");
			}
		}
		
	}


