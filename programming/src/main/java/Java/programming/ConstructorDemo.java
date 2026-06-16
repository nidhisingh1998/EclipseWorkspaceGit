package Java.programming;

public class ConstructorDemo {
	
	//Default Constructor
	public ConstructorDemo()
	{
		System.out.println("I am a default Constructor");
		System.out.println("I am a constructor from Lecture 1");
	}
	//Normal Method
	public void getData()
	{
		System.out.println("I am the method");
	}
	//parameterized constructor
	public ConstructorDemo(int a, int b)
	{
		int c=a+b;
		System.out.println("Parameterized Constructor\t"+c);
	}
	public ConstructorDemo(String s)
	{
		System.out.println(s);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorDemo c=new ConstructorDemo();
		c.getData();
		ConstructorDemo p = new ConstructorDemo(4,5);
		ConstructorDemo p1 = new ConstructorDemo("Hello");
		

	}

}
