package Practice1;

public class Person {
	String name;
	Person(String name)
	{
		this.name=name;
	}
	
	@Override
	public boolean equals(Object o) //Object o=p2-->Object 0=new Person("cheth");  implicit
	{
		//downcasting
		Person p=(Person)o;
		return this.name==p.name;
	}

	public static void main(String[] args) {
		Person p1=new Person("cheth");
		Person p2=new Person("cheth");
        System.out.println(p1.equals(p2));
	}

}
