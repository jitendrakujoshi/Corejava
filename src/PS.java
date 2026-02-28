import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class PS {
	
	
	
	
	@AfterMethod
	public void AfterRun()
	{
		System.out.println("Run me After last");
	}

	public  void doThis() 
	{
		 System.out.println("I am here");
	}
}
