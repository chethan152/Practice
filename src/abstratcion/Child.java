package abstratcion;
interface Father
{
	//Public abstract method
	public abstract void add();
	
}

interface Mother
{
	//Public abstract method
	public abstract void add();
}

public class Child implements Father,Mother
{
	@Override
	public void add()
	{
		System.out.println("child is doing the task");
	}

	public static void main(String[] args) {
		Child c=new Child();
		c.add();

	}

}
