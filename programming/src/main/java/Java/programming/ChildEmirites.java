package Java.programming;

public class ChildEmirites extends parentAircraft {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildEmirites c=new ChildEmirites();
		c.safetyGuidelines();
		c.engine();
		c.bodycolor();
		

	}

	@Override
	public void bodycolor() {
		// TODO Auto-generated method stub
		System.out.println("Red color on the body");
		
	}

}
