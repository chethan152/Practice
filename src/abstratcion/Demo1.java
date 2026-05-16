package abstratcion;

public class Demo1 extends Demo{
	
	@Override
	public void add()
	{
		System.out.println("child is providing implementation");
	}

	public static void main(String[] args) {
		Demo1 d1=new Demo1();
		d1.add();
		System.out.println(d1.n);
		System.out.println(d1.name);
		d1.details();
				
		
				

	}

}
