package non_primitive_typecasting;

class Parent
{
	int hno=1;
}

public class Child extends Parent

{
	String bike="duke";

	public static void main(String[] args) {
		System.out.println("main");
		//Upcasting implicit
		 Parent p=new Child();
		 System.out.println("house no: "+p.hno);
		 //Upcasting explicit
		 Parent p1=(Parent)new Child();
		 System.out.println("house no: "+p1.hno);
		 

	}

}


