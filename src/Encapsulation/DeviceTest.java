package Encapsulation;

public class DeviceTest {

	public static void main(String[] args) {
		// Creating an object for Device class
		Device d1=new Device();
		//print
		System.out.println("Device name: "+d1.getPrice());
		d1.setPrice(876.0f);
		System.out.println("Device name: "+d1.getPrice());
		float price=d1.getPrice();
		System.out.println(price);
		
	}

}
