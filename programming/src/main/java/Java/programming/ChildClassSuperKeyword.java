package Java.programming;

public class ChildClassSuperKeyword extends ParentClassSuperKeyword{
	String name = "Rahul Shettey Academy";
	public void getData()
	{
		System.out.println("I am the method from child class");
		//System.out.println(name);
		super.getDate();
	}
	public ChildClassSuperKeyword()
	{
		super();
		System.out.println("Constructor from child class");
	    
	}
	public void getStringData()
	{
		System.out.println(name);
		System.out.println(super.name);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildClassSuperKeyword cd=new ChildClassSuperKeyword();
		cd.getData();
		cd.getStringData();

	}

}
