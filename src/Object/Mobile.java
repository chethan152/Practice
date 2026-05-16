package Object;

public class Mobile 
{
	


	public static void main(String[] args) {
		Mobile m1=new Mobile();
		Mobile m2=new Mobile();
		Mobile m3=m1;
		System.out.println(m1.toString());
		System.out.println(m2);
		System.out.println(m3==m1);
		System.out.println(m3==m2);

	}

}
