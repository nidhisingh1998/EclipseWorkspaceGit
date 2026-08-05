package Listeners;

import org.testng.annotations.Test;

public class IAnnotationTransformerExample 
{
	  IAnnotationTransformerClass obj=new IAnnotationTransformerClass();
 @Test(invocationCount=5)
   public void testInnvocationCount()
   {
	 
	   System.out.println("Currently Innvocation count is 5 but at run time it should be  "+obj.counter);
	   
   }
}
