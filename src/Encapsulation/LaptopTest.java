package Encapsulation;


public class LaptopTest {

	public static void main(String[] args) {
		//Creating an object for Laptop class
		Laptop l1=new Laptop();
		System.out.println("Password: "+l1.getPassword());
		l1.setPassword("fhdfjdhf*&^");
		System.out.println("Password: "+l1.getPassword());
		String res=l1.getPassword();
		System.out.println(res);
	}

}
