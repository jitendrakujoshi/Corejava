
public class constructdemo {
	
	
	public constructdemo()
	{
		System.out.println(" I am in the constructor");
	}
	
	
	
	public constructdemo(int a,int b)
	{
		System.out.println(" I am in the parameterized constructor");
	}
	
	public void getdata()
	{
		System.out.println("I am the method");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		constructdemo cd= new constructdemo();
		constructdemo c= new constructdemo(1,2);


	}

}
