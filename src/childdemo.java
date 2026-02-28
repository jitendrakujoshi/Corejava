
public class childdemo extends parentdemo{
	
	
	String name= "Qaclick academy";
	
	public childdemo() 
	{
		super();
		System.out.println("child conctructor");
	}
	
	
	
	
	
	
	public void getStringdata()
	{
		System.out.println(name);
		System.out.println(super.name);

	}
	
	public void getData()
	{
		super.getData();

		System.out.println("I am in child class");

	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		childdemo cd = new childdemo();
		cd.getStringdata();
		cd.getData();
		
		
		
		
		
		
		
		
		
		

	}

}
