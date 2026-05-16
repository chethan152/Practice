package Non_static_variable;

public class Employee {
	//non-static variable
	int id;
	double salary;

	public static void main(String[] args) {
		Employee e=new Employee();
		Employee e1=new Employee();
		e.id=1;
		e.salary=10000;
		e1.id=2;
		e1.salary=11000;
		System.out.println("id: "+e.id+" "+"salary: "+e.salary
				);
		System.out.println("id: "+e1.id+" "+"salary: "+e1.salary);
		

	}

}
