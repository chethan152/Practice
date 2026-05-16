package Constructor;

public class Test {
	
	//No-arg Constructor
	public Test()
	{
		System.out.println("no-arg Constructor");
	}

	public static void main(String[] args) {
		System.out.println("main");
		//Creating an object for Test Class
		new Test();
		Test t1=new Test();
		
		

	}

}


