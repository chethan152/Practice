package Non_static_variable;

class Mobile
{
	String brand;
}

public class Device {

	public static void main(String[] args) {
		Mobile m1=new Mobile();
		Mobile m2=new Mobile();
		Mobile m3=m1;
		m1.brand="oppo";
		m2.brand="samsung";
		System.out.println(m1.brand);
		System.out.println(m2.brand);
		System.out.println(m3==m1);

	}

}
