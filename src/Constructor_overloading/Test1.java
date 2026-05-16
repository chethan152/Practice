package Constructor_overloading;

public class Test1 {
//Constructor overloading based on the length of arguments	
	//no-arg Constructor
	Test1()
	{
		System.out.println("no-arg Constructor");
	}
	
	//Parameterized Constructor
	Test1(int n)
	{
		System.out.println("Parameterized Constructor");
		System.out.println("n: "+n);
	}

	public static void main(String[] args) {
		System.out.println("start");
		//Test1 t1=new Test1();
		new Test1();
		new Test1(10);
		System.out.println("End");
		
		

	}

}
