package Encapsulation;

public class BookTest {

	public static void main(String[] args) {
		//Creating an object for Book class
		Book b1=new Book();
		//Print
		System.out.println("Book price: "+b1.getPrice());
		b1.setPrice(899.0f);
		//print
		System.out.println("Book price: "+b1.getPrice());
		//Store
		float res=b1.getPrice();
		System.out.println(res);

	}

}
