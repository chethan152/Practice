package Non_static_variable;

public class Car {
//non-static variable
	String brand;
	double price;
	String color;
	
	
	public static void main(String[] args) {
		
System.out.println("welcome");
//Creating an object for Car class
   Car c1=new Car();
   Car c2=new Car();
   
   //Initialising non-static variable
   c1.brand="Maruti";
   c1.price=90909;
   c1.color="blue";
   c2.brand="Mari";
   c2.price=909;
   c2.color="black";
		   
		   //Fetching non-static variables
		   System.out.println("c1 brand:"+c1.brand);
		   System.out.println("c1 price:"+c1.price);
		   System.out.println("c1 color:"+c1.color);
		   System.out.println("c1 brand:"+c2.brand);
		   System.out.println("c1 price:"+c2.price);
		   System.out.println("c1 color:"+c2.color);
		   
	}

}
