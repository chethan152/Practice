package PreProgram;

public class Step2_Patterns {

	public static void main(String[] args) {
		int n=5;
		System.out.println("----X shape diagnol----");
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if(i==j || i+j==n+1	)
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}

	}

}
