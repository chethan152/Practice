package Object_class;

public class Person extends Object
{
   //non-static variable
	String name;
	Person(String name)
	{
		this.name=name;
	}
	
	public static void main(String[] args) {
		Person p1=new Person("darshan");
		Person p2=new Person("dar");
		System.out.println(p1.equals(p2));
	}

}
