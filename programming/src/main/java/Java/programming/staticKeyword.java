package Java.programming;

public class staticKeyword {
	String name;
	String Address;
	static String City = "Banglore";
	static int i=0;
	staticKeyword(String name,String Address)
	{
		this.name=name;
		this.Address=Address;
		i++;
		System.out.println(i);
	}
	public void getAddress()
	{
		System.out.println(Address+" "+City);
	}

	public static void getCity()
	{
		System.out.println(City);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		staticKeyword sv1=new staticKeyword("Bob", "Jayanagar");
		staticKeyword sv2=new staticKeyword("Ram", "jayanagar");
		sv1.getAddress();
		sv2.getAddress();
		staticKeyword.getCity();
		staticKeyword.i=4;
		staticKeyword.City="Banglore";
		sv1.Address="Hooghly";
		sv2.name="Radha";
		
		

	}

}
