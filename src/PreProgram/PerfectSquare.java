package PreProgram;

public class PerfectSquare {

	public static void main(String[] args) {
		int n=9;
		int rt=0;
		for(int i=1;i<=n;i++)
		{
			if(i*i==n)
			{
				rt=i;
			}
		}
		if(rt!=0)
			System.out.println("Perfect sq");
		else
			System.out.println("Not a perfect sq");

	}

}
