package Java.programming;

public class ChildVehicle extends ParentVehicle {
	
	public void Engine()
	{
		System.out.println("Implement Engine code");
	}
	public void color()
	{
		System.out.println(color);
	}
	//Method overridding by creating audioSystem method on child class and overriding 
	//child audiosystem method with parent audiosystem method 
	public void audioSystem()
	{
		System.out.println("Implement child Audio System code");
	}
	//Method Overloading
	public void getData(int a)
	{
		System.out.println(a);
	}
	public void getData(String a)
	{
		System.out.println(a);
	}
	public void getData(int a,int b)
	{
		System.out.println(a+"\t"+b);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildVehicle c=new ChildVehicle();
		c.color();
		c.Engine();
		c.audioSystem();
		c.gear();
		c.getData(2);
		c.getData("Hello");
		c.getData(2, 3);

	}

}
