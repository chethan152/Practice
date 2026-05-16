package Array;

public class Ex2 
{
	//Parameterized method
	public static String details(int id,String location)
	{
		
		return "id: "+id+","+"location: "+location;
		
	}
	

	public static void main(String[] args) 
	{
		
		//System.out.println(details(1,"ch"));  //print
		String res=details(1,"ch");
		System.out.println(res);
		//System.out.println(details(2,"dg"));
		String res1=details(2,"as");
		System.out.println(res1);
	

	}

}


//Types of method:
//	Based on arguments:
//		1.No-arg method
//		modifier return type name()
//				public static void name()
//				
//				A method without formal arguments is known as no-arg method.
//				
//		2.Parameterized method:
//			modifier return type name(formal arguments/local variables)
//			public static void name(int a,int b)
//			A method with formal arguments is known as parameterized method
//			
//			what is formal argument-creating a variable at the method declaration statement is known as formal arguments/local variables
//			actual argument-The values which are passed at method calling statement is known as actual arguments
//			
//			Based on modifiers:
//				static method,abstract method,final method,non static method,concrete method
//			
//					}