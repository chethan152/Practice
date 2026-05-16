package Access_modifier;

public class Test {
	//public non-static variable
	String name="chethan";
	
	//public non-static method
	public void details()
	{
		System.out.println("Test details");
	}

	public static void main(String[] args) {
		//Create an object for Test class
		Test t=new Test();
		System.out.println(t.name);
		t.details();
	}

}
