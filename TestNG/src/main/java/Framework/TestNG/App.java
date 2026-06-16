package Framework.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Hello world!
 */
public class App {
	@Test
    public void defaultClass()
    {
        System.out.println("Hello World!");
        Assert.assertTrue(false);
    }
}
