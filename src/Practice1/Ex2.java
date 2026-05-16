package Practice1;

import java.io.File;
import java.io.IOException;

public class Ex2 {

	public static void main(String[] args) {
		//Create an object for File
				File f=new File("C:\\e193\\File3.txt");
				try
				{
					f.createNewFile();
				}
				catch(IOException e)
				{
					System.out.println("pls enter correct path");
				}

	}

}
