package Static;

public class Company {

	static String name="ABC";
	
	public static void main(String[] args) {
		//Accessing Static variables
		//Directly
		System.out.println("Company name:"+name);
		//by using classname as ref
		System.out.println("Company name:"+Company.name);
		Company c1=new Company();
        System.out.println("Company name:"+c1.name);
	}

}
