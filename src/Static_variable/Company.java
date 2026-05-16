package Static_variable;

public class Company {
	//static variable
	static String name="Google";

	public static void main(String[] args) {
		//accessing or fetching static variable in 3 ways: var,classname.ref and obj.ref
		
		//accessing static variable directly by variable
		System.out.println("Company name:"+name);
		
		//accessing static variable by classname as ref
		System.out.println("Company name:"+Company.name);
		
		
		//accessing static variable by using obj as ref
		//Creating an object for Company class
		Company c1=new Company();
		System.out.println("Company name:"+c1.name);

	}

}
