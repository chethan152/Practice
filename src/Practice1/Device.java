package Practice1;

public class Device {
	String name;
	Device(String name)
	{
		this.name=name;
	}
	
	@Override
	public boolean equals(Object o) //Object o=d2;  Object o=new Device("samsung");
	{
		//downcasting
		Device d=(Device)o;
		return this.name==d.name;
	}

	public static void main(String[] args) {
		Device d1=new Device("samsung");
		Device d2=new Device("oppo");
		Device d3=new Device("apple");
		System.out.println(d1.equals(d2));

	}

}
