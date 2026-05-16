package Practice1;



public class Ex1 {

	public static void main(String[] args) 
	{
		//Create an array
		int rno[]=new int[2];
		//Initializing array elements
		rno[0]=10;
		rno[1]=20;
		System.out.println(rno.length);
		
		try
		{
			for(int i=0;i<=rno.length;i++)
			{
				System.out.println(rno[i]);
			}
	          	
		}
		
		catch(ArrayIndexOutOfBoundsException OB)
		{
			System.out.println("Error");
		}
		  
	}
}






