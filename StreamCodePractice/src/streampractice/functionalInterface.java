package streampractice;

@FunctionalInterface
interface cab
{
	public void bookcab();
	//public void bookcar();
}

class ola implements cab
{

	public void bookcab() {
		// TODO Auto-generated method stub
		System.out.println("Ola cab is booked ......");
	}
	
}

public class functionalInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ola obj=new ola();
		cab obj1=new ola();
		obj.bookcab();
		obj1.bookcab();

	}

}
