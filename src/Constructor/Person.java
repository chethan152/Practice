package Constructor;

public class Person {
	//no-arg Constructor
	public Person()
	{
		System.out.println("no-arg Const");
	}

	public static void main(String[] args) {
		System.out.println("start");
		//Creating an object for Person Class
		new Person();
		System.out.println("end");
		

	}

}
