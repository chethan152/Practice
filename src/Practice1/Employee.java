package Practice1;

public class Employee {
   //non-static variable
	int rno=244;
	
	public static void main(String[] args) {
		Employee e=null;
		
		
		try
		{
			//e=new Employee();
			System.out.println(e.rno);
		}
		
		catch(NullPointerException n)
		{
			System.out.println("Object creation is mandatory");
		}
		
		catch(Throwable t)
		{
			System.out.println("facing some problem");
		}

	}

}

