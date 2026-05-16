package Java_Practice;

public class Example1 {
	//method syntax or parameterized method
	public static void details(int rno,String name)  //method declaration
	{
		System.out.println("student data:"); 
		System.out.println("roll no: "+rno);  
		System.out.println("name: "+name);
	}

	public static void main(String[] args) {
		System.out.println("start");
		details(10,"chethan");  //method calling statement
		System.out.println("***********");
		details(20,"nethra");
		System.out.println("end");

	}

}
