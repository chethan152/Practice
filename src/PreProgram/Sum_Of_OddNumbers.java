package PreProgram;

public class Sum_Of_OddNumbers {

	public static void main(String[] args) {
		int sum=0;
		for(int n=1;n<=10;n++)
		{
			if(n%2!=0)
			{
				sum=sum+n;
			}
		}
		System.out.println("sum of all odd nos: "+sum);

	}

}
