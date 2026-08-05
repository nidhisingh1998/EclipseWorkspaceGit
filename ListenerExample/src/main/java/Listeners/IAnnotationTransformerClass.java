package Listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

public class IAnnotationTransformerClass implements IAnnotationTransformer
{
	int counter=3;
   public void transform(ITestAnnotation testannotation, Class testClass, Method testMethod, Constructor testConstructor)
   {
	   
	   if(testMethod.getName().equals("testInnvocationCount"))
	   {
		   System.out.println("Innvocation count is changing for method  "+testMethod.getName());
		   testannotation.setInvocationCount(counter);
		   
	   }
   }
}
