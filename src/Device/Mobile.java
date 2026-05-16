package Device;

public class Mobile {
	
	//static-variable
	static String name="oppo";
	static double price=80000;
	static String color="blue";

	public static void main(String[] args) {
		//accessing static variable directly by using variable
		System.out.println("Mobile name:"+name);
		
		//accessing static variable by using classname as ref
		System.out.println("Mobile price:"+Mobile.price);

		//accessing static variable by using obj as ref
		Mobile m1=new Mobile();
		System.out.println("Mobile color:"+m1.color);
	}

}
