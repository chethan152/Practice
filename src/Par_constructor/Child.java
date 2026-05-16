package Par_constructor;

class Parent
{
	//Parameterized Constructor
	Parent(String name,double price)
	{
		System.out.println("name: "+name);
		System.out.println("price: "+price);
	}
}

public class Child extends Parent
{
	//Parameterized constructor
	Child(String name,double price,int id)
	{
		super(name,price);
		System.out.println("id: "+id );
		
	}

	public static void main(String[] args) {
		System.out.println("main method");
        new Child("Krishna",30000,1);
	}

}
