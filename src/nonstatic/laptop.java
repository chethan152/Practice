package nonstatic;

public class laptop {

	String brand1;
	String brand2;
	String brand3;
	
	public static void main(String[] args) {
		
		//Creating an object for laptop class
		laptop l1=new laptop();
		laptop l2=new laptop();
		laptop l3=new laptop();
		
		//Initializing non static variables
		l1.brand1="dell";
		l2.brand2="HP";
		l3.brand3="Lenovo";
		
		//Fetching non-static variables
		System.out.println("brand1:"+l1.brand1);
		System.out.println("brand2:"+l2.brand2);
		System.out.println("brand2:"+l2.brand3);

	}

}
