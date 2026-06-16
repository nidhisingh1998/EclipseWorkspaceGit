package Java.programming;

public class Constructor {
	String name; int id;
	public Constructor()
	{
		System.out.println("This is Default Constructor");
	}
	public Constructor(String name, int id)
	{
		System.out.println("This is Parameterized Constructor");
		this.name=name;
		this.id=id;
	}
	public Constructor(Constructor obj)
	{
		System.out.println("This is Copy Constructor");
		this.name=obj.name;
		this.id=obj.id;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Constructor c0=new Constructor();	
	   Constructor c1=new Constructor("Nidhi",21);
       System.out.println(c1.name+" "+c1.id);
       Constructor c2=new Constructor(c1);
       System.out.println(c2.name+" "+c2.id);
    
	}

}
