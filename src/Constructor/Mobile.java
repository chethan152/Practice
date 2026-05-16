package Constructor;

public class Mobile {
	public void Mobile()
	{
		System.out.println("no-arg Constructor");
	}

	public static void main(String[] args) {
		System.out.println("Main method starts");
		
		Mobile d1=new Mobile();
		System.out.println(d1);
		
	}

}

