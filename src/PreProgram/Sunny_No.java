package PreProgram;

public class Sunny_No {

	public static void main(String[] args) {
		int n=37;
		int n1=n+1;
		boolean flag=false;
		for(int i=1;i<=n1;i++)
		{
		if(i*i==n1)
		{
			flag=true;
		
		}
		}
	
		if(flag==true)
			System.out.println("given no is sunny: "+n);
		else
			System.out.println("given no is not a sunny: "+n);
		
	}

}
