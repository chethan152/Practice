package Java_Practice;

public class Ex2 {
	public static String name(String name,String brand)
	{
		
		return name+" "+brand;
	}

	public static void main(String[] args) {
		System.out.println("start");
		System.out.println(name("chethan","samsung")); //print
		System.out.println("**");
		String res=name("nethra","oppo");
		System.out.println(res);  //store

	}

}
