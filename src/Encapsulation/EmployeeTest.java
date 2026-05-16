package Encapsulation;

public class EmployeeTest {

	public static void main(String[] args) {
		// Creating an object for Employee class
		Employee e1=new Employee();
		System.out.println("id: "+e1.getid());
		e1.setid(3);
		System.out.println("id: "+e1.getid());
		int res=e1.getid();
		System.out.println(res);

	}

}
