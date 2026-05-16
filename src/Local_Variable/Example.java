package Local_Variable;

public class Example {
	
	//non static variable
	String brand;
	double price;
	
	Example(String brand,double price)
	{
		this.brand=brand;
		this.price=price;
		
	}

	public static void main(String[] args) {
		System.out.println("main");
		Example e1=new Example("abc",3000);
		Example e2=new Example("def",2000);
		System.out.println(e1.brand);
		System.out.println(e1.price);
		System.out.println(e2.brand);
		System.out.println(e2.price);


	}

}
