package Non_static_variable;

public class Ex1 {
	//non-static variable
	String name;

	public static void main(String[] args) {
		Ex1 e=new Ex1();
		Ex1 e1=new Ex1();
		e.name="tom";
		e1.name="jeery";
		//System.out.println(marks);  //access directly by variable
		System.out.println("name: "+e.name);
		System.out.println("name: "+e1.name);
		
		
	}

}


