package nonstatic;

public class empid {
//non static variable
	int id;
	
	public static void main(String[] args) {
		//Creating an object for empid class
		empid e1=new empid();
		empid e2=new empid();
		//Initialzing non-static variables
		e1.id=101;
		System.out.println("empid:"+e1.id);
		System.out.println("empid:"+e2.id);
		

	}

}
