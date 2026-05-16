package Practice1;

public class Book {
	
	String name;
	Book(String name)
	{
		this.name=name;
	}

	public static void main(String[] args) {
		Book b1=new Book("java");
		Book b2=new Book("java");
		System.out.println(b2.equals(b1));

	}

}
