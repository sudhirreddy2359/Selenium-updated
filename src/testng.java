import org.testng.annotations.Test;



import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testng {
	@Test
	public void test()
	{
		System.out.println("test");
	}
	@BeforeClass 
	public void bc()
	{
		
		System.out.println("before class");
	}
	@BeforeMethod
	public void bm()
	{
		System.out.println("before method");
	}
	@BeforeSuite
	public void bs() 
	{
		System.out.println("before suite");
	}
	@BeforeTest
	public void bt()
	{
		System.out.println("before test");
	}
	@AfterMethod
	public void am()
	{
		System.out.println("after method");
	}
	@AfterSuite
	public void as()
	{
		System.out.println("after suite");
	}
	@AfterClass
	public void ac()
	{
		System.out.println("after class");
	}
	@AfterTest
	public void at()
	{
		System.out.println("After test");
	}
}