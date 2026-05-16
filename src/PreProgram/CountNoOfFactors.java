package PreProgram;

public class CountNoOfFactors {

	public static void main(String[] args) {
		int n=52;
		int count=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				count=count+i;
			}
		}
     System.out.println(count);
	}

}
