import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PS1 extends PS{
	
	
	@BeforeMethod
	public void beforeRun()
	{
		System.out.println("Run me first");
	}
	
	
	

	@Test
	public void testRun()
	{
		PS2 ps2 = new PS2(3);
		int a=3;
		doThis();
		
		System.out.println(ps2.increment(3));
		System.out.println(ps2.decrement(3));

		System.out.println(ps2.multiplyThree());

		
		
	}

}
