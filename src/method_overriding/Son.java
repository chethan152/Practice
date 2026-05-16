package method_overriding;
class Father
{
	final void house()
	{
		System.out.println("house color is red");
	}
}


public class Son extends Father{
	
	

	public static void main(String[] args) 
	{
		//Inheriting final method to the child class
		Son s=new Son();
		s.house();
		
	}

}



//if we declare a method as final we cannot override it but we can inherit final method to the child class
//we cannot override private method,static method and final method
