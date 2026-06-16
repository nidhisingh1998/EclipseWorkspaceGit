package Java.programming;

class Human
{
	private String name;
	private int age;
	public String getName()
	{
		return name;
	}
	public int getAge()
	{
		return age;
	}
	public void setName(String n)
	{
		name=n;
	}
	public void setAge(int a)
	{
		age=a;;
	}
}

public class Encapsulation{
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Human p=new Human();
		p.setName("ARUN");
		p.setAge(29);
		System.out.print(p.getName()+"  :  "+p.getAge());
		
		
		

	}
	

}
