package Non_static_variable;

public class Student {

	//non-static variable
	int id;
	
	public static void main(String[] args) {
		System.out.println("welcome");
//Creating an object for Student 
		Student s1=new Student();
		Student s2=new Student();
		//Initialising non-static var
		s1.id=1;
		s2.id=2;
		//System.out.println(new Student());
		//Fetching non-static var
		System.out.println(s1.id);
		System.out.println(s2.id);
	}

}
