package thrd;
class Job implements Runnable
{
	int start,end;
	Job(int s,int e)
		{
			start=s; end=e;
		}
	public void run()
		{
			for(int i=start;i<=end;i++)
			{
				System.out.println("thread->"+Thread.currentThread().getName()+" : "+i);
				try{
							Thread.sleep(100);// sleep for 100 milliseconds
					}
				catch(InterruptedException ex){ex.printStackTrace();}	
			}	
	System.out.println(Thread.currentThread()+ " : thread Finished....");	
	 }
}
public class RunnableInterface 
  {
	public static void main(String[] args) 
	{
			Job obj1=new Job(1,3);
			Job obj2=new Job(6,8);
			Thread thrd1=new Thread(obj1);
			thrd1.setName("Real");
			Thread thrd2=new Thread(obj2);
			thrd2.setName("Java");
			
			thrd1.start();
			thrd2.start();
	}
 }
	//OUTPUT
				/*thread->Real : 1
				thread->Java : 6
				thread->Real : 2
				thread->Java : 7
				thread->Java : 8
				thread->Real : 3
				Thread[Real,5,main] : thread Finished....
				Thread[Java,5,main] : thread Finished....
				 */