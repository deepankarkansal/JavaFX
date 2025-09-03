package oct2018;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class fileKlass2 {

	public static void main(String[] args) throws IOException 
	{
	/*	File f=new File("d:\\deldir\\dd.txt");
		System.out.println(f.isFile());*/
		
//		File f=new File("d:\\deldir\\ee.txt");
//		System.out.println(f.exists());
//		System.out.println(f.isFile());

/*		File f=new File("d:\\deldir\\ee.txt");
		System.out.println(f.createNewFile());
*/		

/*		File f=new File("d:\\deldir\\ee.txt");
		System.out.println(f.delete());
*/
		/*File f=new File("d:\\deldir\\subdir");
		System.out.println(f.mkdir());*/
		
		/*File f=new File("d:\\deldir\\subdir");
		System.out.println(f.delete());*/
		
		
		/*File f=new File("d:\\deldir\\ff.png");
		File nw=new File("d:\\deldir\\ff.txt");
		System.out.println(f.renameTo(nw));*/
		
		/*Scanner cin=new Scanner(System.in);
		System.out.println("Enter Fule Path:");
		String path=cin.next();
		System.out.println("Path="+path);*/
		
		/*File f=new File("d:\\deldir\\ff.txt");
		System.out.println(f.canWrite());*/
		
		File dir=new File("d:\\deldir");
		File ary[]= dir.listFiles();
		int cf=0,cd=0;
		for (File file : ary) 
		{
			if(file.isFile())
				{
					cf++;
					System.out.println(file.getCanonicalPath());
				}
			else
			{
				cd++;
				System.out.println("[ "+file.getCanonicalPath()+" ]");
			}
		}
		System.out.println("No. Of files="+cf);
		System.out.println("No. Of dirs="+cd);
	}
}
