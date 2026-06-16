package Inheritance;

import org.testng.annotations.Test;

public class PS1 extends PS2{
	public PS1(int a) {
		super(a);
		// TODO Auto-generated constructor stub
		
	}

	@Test
	public void testRun()
	{
		
		PS2 ps2=new PS2(3);
		int a=3;
		DoThis();
		System.out.println(ps2.Increment());
		System.out.println(ps2.decrement());
		
	}
	

}
