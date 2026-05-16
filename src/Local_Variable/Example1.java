package Local_Variable;

public class Example1 {
	//non static variable
	int n=53;
	
	Example1(int n)
	{
		
		System.out.println("num: "+n);
		System.out.println("n: "+this.n);
		//System.out.println("num: "+num);
	
	}

	public static void main(String[] args) {
		System.out.println("main");
		new Example1(1);
	}

}
