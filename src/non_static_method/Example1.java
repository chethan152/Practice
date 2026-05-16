
package non_static_method;

public class Example1 {
	//non-static method
	public void model()
	{
		System.out.println("non-static method");
	}

	public static void main(String[] args) {
		Example1 m1=new Example1();
		m1.model();
		Example1 m2=new Example1();
		m2.model();
				
		

	}

}
