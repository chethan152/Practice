package Static;

class Mobile{
	static String name1="oppo";
	static String name2="DD";
}
public class Device {

	public static void main(String[] args) {
		//Accessing static var directly
		//System.out.println("Mobile name:"+name);
		System.out.println("Mobile name:"+Mobile.name1);
		Mobile m1=new Mobile();
		Mobile m2=new Mobile();
		System.out.println("Mobile name"+m1.name1);
		System.out.println("Mobile name"+m2.name2);
		
		

	}

}
