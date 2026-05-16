package non_primitive_typecasting;

class Device
{
	public void devdet()
	{
		System.out.println("dev details");
	}
}

public class Mobile extends Device
{
	public void mobdet()
	{
		System.out.println("mob details");
	}

	public static void main(String[] args) {
		Device d=new Mobile();
		d.devdet();
		Mobile m=(Mobile)d;
		m.devdet();
		m.mobdet();

	}

}
