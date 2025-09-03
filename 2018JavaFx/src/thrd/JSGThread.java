package thrd;

class A extends Thread
{
	public void run()
	{
		for (int i = 1; i <=5; i++)
		{
			System.out.println(getName()+i);
			try{Thread.sleep(1000);}catch(Exception ex){}
			
		}
		System.out.println(getName()+"Thread Finished...");
	}
}
class B extends Thread
{
	public void run()
	{
		for (int i = 6; i <=10; i++)
		{
			System.out.println(getName()+i);
			try{Thread.sleep(1000);}catch(Exception ex){}
			
		}
		System.out.println(getName()+"Thread Finished...");
	}
}
public class JSGThread {

	public static void main(String[] args) 
	{
		A th1=new A();
		B th2=new B();
		
		th1.setName("Real :");
		th2.setName("Java : ");
		th1.start();
		th2.start();
		
	}

}
