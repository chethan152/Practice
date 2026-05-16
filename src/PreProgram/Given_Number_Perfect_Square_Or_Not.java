package PreProgram;

public class Given_Number_Perfect_Square_Or_Not {

	public static void main(String[] args) {
		int n=4;
		for(int i=1;i<=n;i++)
		{
			if(i*i==n)
			{
				System.out.println("Given no is perfect square:"+n);
				break;
			}
			else
			{
				System.out.println("Given no is not a perfect square: "+n);
				break;
			}
		}

	}

}
