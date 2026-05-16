package abstratcion;

public class Example2 implements Example1{
	
@Override
public void add()
{
	System.out.println("method");
}

	public static void main(String[] args) {
		Example2 e=new Example2();
		e.demo();
		e.add();
		System.out.println(e.n);

	}

}
