package Access_modifier;

public class ATM {
	//privtae static method
	private static void details()
	{
		System.out.println("hi");
	}

	public static void main(String[] args) {
		ATM a=new ATM();
		details();

	}

}
