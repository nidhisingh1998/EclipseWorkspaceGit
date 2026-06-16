package Java.programming;

class A extends Thread 
{
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			if(i==3) 
			{
				Thread.yield();
			System.out.print("\t From Thread A:i=\t"+i);
			}
		}
		System.out.println("Exit from class A");
		
	}
}
class B extends Thread
{
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			System.out.print("From Thread B:i=\t "+i);
			if(i==3)
				break;
		}
		System.out.println("Exit from class B");
	}
}
class C extends Thread{
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			System.out.print("\t From Thread C:i\t"+i);
			if(i==1)
				try
			{
					Thread.sleep(1000);
			}
			catch(Exception e)
			{
				System.out.print("\t From Thread C:i\t"+i);
			}
		}
		System.out.println("Exit from class C");
			
	}
	
}

public class MultiThread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A threadA=new A();
		B threadB=new B();
		C threadC=new C();
		System.out.println("Start thread A:");
		threadA.start();
		System.out.println("Start thread B:");
		threadB.start();
		System.out.println("Start thread C:");
		threadC.start();
				

	}

}
