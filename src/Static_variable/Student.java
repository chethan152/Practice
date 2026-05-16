package Static_variable;

public class Student {
//Static-variable
	static String batch="123";
	
	public static void main(String[] args) {
		//accessing static variables in 3 ways
		//directly using Variable name
		//classname as reference classname.ref
		//object as reference    obj.ref
		
		//Accessing statc variable by using variable name
		System.out.println("Student batch:"+batch);
		
		//Accessing static variable by using classname as ref
		System.out.println("Student batch:"+Student.batch);
		
		//Accessing static variable by using object as reference
		//Creating an object for Student class
		Student s1=new Student();
		System.out.println("Student bat"
				+ "ch:"+s1.batch);

	}

}
