package Method;

public class Ex2 {
	
	int rno=1;
	public static String demo(String name)
	{
		return name;
	}

	public static void main(String[] args) {
		Ex2 e=new Ex2();
		System.out.println(e.rno);
        System.out.println(e.demo("chethan"));
	}

}
