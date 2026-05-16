package Object_class;

public class Student extends Object
{
	//non-static variable
	int rno=10;
	@Override
	public String toString()
	{
		return "rno:"+rno;
	}

	public static void main(String[] args) {
		Student s=new Student();
		System.out.println(s.toString());
		System.out.println(s);

	}

}
