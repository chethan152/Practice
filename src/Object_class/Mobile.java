package Object_class;

public class Mobile extends Object{
	//non-static variable
	String name="samsung";
	String color="blue";
	
	
	@Override
	public String toString()
	{
		return "name: "+name+" "+"color: "+color;
	}

	public static void main(String[] args) {
		Mobile m=new Mobile();
		System.out.println(m);
		System.out.println(m.toString());

	}

}
