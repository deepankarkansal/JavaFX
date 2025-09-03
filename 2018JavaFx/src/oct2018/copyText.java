package oct2018;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class copyText {

	public static void main(String[] args) throws IOException 
	{
		FileReader rdr=new FileReader("d:\\deldir\\Product.java");
		FileWriter wrtr=new FileWriter("d:\\deldir\\ProductCopy.java");
		
		while(true)
		{
			int ch=rdr.read();
			if(ch==-1) break;
			wrtr.write(ch);
			System.out.print((char)ch);
		}
		
		System.out.println("File Copied");
		rdr.close();
		wrtr.close();
	}

}
