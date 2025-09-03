package oct2018;

import java.io.File;
import java.io.IOException;

public class FileKlass {

	public static void main(String[] args) throws IOException 
	{
		File f=new File("z:\\realjava\\file4.txt");
		/*try {
			System.out.println(f.createNewFile());
		} 
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		File f2=new File("z:\\realjava","file4.txt");
		File dir=new File("z:\\realjava");
		File f3=new File(dir,"file4.txt");
		
		System.out.println(f3.getAbsolutePath());
		System.out.println(f3.getCanonicalPath());
		
		System.out.println(f3.getParent());
		
		System.out.println(f3.getName());
		
		File f5=new File("oke.txt");
		System.out.println(f5.getAbsolutePath());
		f5.createNewFile();
		System.out.println(f5.isFile());
		
		File dr=new File("d:\\realjava");
		System.out.println(dr.isDirectory());
		
		File []list=dr.listFiles();
		int flc=0,drc=0;
		for (File ref : list) 
		{
			System.out.println(ref.getName());
			if(ref.isFile())
				flc++;
			else
				drc++;
		}
		
		System.out.println("Files="+flc+"  Dirs="+drc);
		
		File dr1=new File("d:\\deldir");
		System.out.println(dr1.mkdir());
		
		System.out.println(dr1.delete());
		
		String ars[]=dr.list();
		for (String string : ars) {
			System.out.println(string);
		}

	}

}
