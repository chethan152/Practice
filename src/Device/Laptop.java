package Device;

public class Laptop {
	//non-static variable
	String name;
	int price;
	String color;
	

	public static void main(String[] args) {
		System.out.println("Main method starts");
		
		//Creating an object for Laptop class
		Laptop l1=new Laptop();
		Laptop l2=new Laptop();
		Laptop l3=new Laptop();
		
		//Initialising non-static variable
		l1.name="oppo";
		l2.price=20000;
		l3.color="black";
		
		//Fetching non-static variables
		System.out.println("name:"+l1.name);
		System.out.println("price:"+l2.price);
		System.out.println("color:"+l3.color);
		

	}

}
