package non_static_method;

public class demo {
	//Non-static method
	public void demo()
	{
		System.out.println("Non static method");
	}

	public static void main(String[] args) {
		System.out.println("main method starts");
		//Creating an object for non-static method
		demo d1=new demo();
		d1.demo();
		System.out.println(new demo());
	}

}
