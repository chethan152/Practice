package Method_overloading;

public class Example1 {
	
	//ststic method
	public static void sample(int n)
	{
		System.out.println(n);
	}
	
	//static method
	public static void sample(double d)
	{
		System.out.println(d);
	}

	public static void main(String[] args) {
		sample(10);
		sample(10.0d);
		sample('Z');

	}

}
