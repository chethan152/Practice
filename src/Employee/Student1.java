package Employee;

public class Student1 {
	//non-static variable
	int id=101;
	int salary=80000;
	

	public static void main(String[] args) {
		System.out.println("welcome");
		
		//Creating an object for Student1 class
		Student1 s1=new Student1();
		//Student1 s2=new Student1();
		
		
		
		//Fetching non-static variables
		System.out.println("Student1 id:"+s1.id);
		System.out.println("Student1 salary:"+s1.salary);
	    //System.out.println("Student2 id:"+s2.id);
		//System.out.println("Student2 salary:"+s2.salary);

	}

}
