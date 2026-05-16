package PreProgram;

public class Print_Square_Root_range_1_to_50 {

	public static void main(String[] args) {
		System.out.println("Number->Squareroot");
		int n=50;
		for(int n=1;n<=50;n++)
		{
			for(int i=1;i<=n;i++)
			{
				if(i*i==n)
				{
					System.out.println(n+"->"+i);
				}
			}
		}

	}

}
