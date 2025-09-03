package oct2018;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class copyPic {

	public static void main(String[] args) throws FileNotFoundException
	{
			FileInputStream in=new FileInputStream("33.jpg");
			
			File des=new File("d:\\deldir\\44.jpg");
			FileOutputStream out=new FileOutputStream(des);
			
			while(true)
			{
				try {
					int i=in.read();
					if(i==-1)
						break;
					out.write(i);
			     	}
				catch (IOException e) 
				{
					e.printStackTrace();
				}
				
			}
			System.out.println("File copied");
					

	}

}
