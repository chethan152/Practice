package Parameterized_Constructor;

public class Book {
	//non static variable
	String Bookname;
	double price;
	
	//Parameterized Constructor
	
	public Book(String Bookname,double price)
	{
		
		this.Bookname=Bookname;
		this.price=price;
	}
	

	public static void main(String[] args) {
		System.out.println("main");
		Book b1=new Book("ABC",1200);
		System.out.println(b1.Bookname);
		System.out.println(b1.price);

	}

}
