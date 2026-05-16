package Practice1;

public class Student 
{
	int rno=10;
	
	@Override
	public String toString()
	{
		return "rno: "+rno;
	}

	public static void main(String[] args) {
		Student s=new Student();
		System.out.println(s.toString());

	}

}
