package Methodspractice;

public class Example1 {
	
	//Parameterized method
	public static double demo(double no)
	{
		//return statement
		return 90.0+no;
		
		
	}
	
	public static void main(String[] args)
	{
		System.out.println("Main method starts");
		//Method calling statement
		//demo("chethan");
		//System.out.println(demo(92.0d));
		double result=demo(92.0d);
		System.out.println(result);
		//System.out.println(demo());
		//String result=demo();
		//System.out.println(result);
	}
}
