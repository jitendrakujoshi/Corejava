
public class staticVar {

	
	String name;
	String address;
	static String  city = "Pilani";
	
	staticVar(String name, String address)
	{
		this.name= name;
		this.address= address;
		
	}
	public void getAddress()
	{
		System.out.println(name+" "+ address+" "+city);
		//return address;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		staticVar obj = new staticVar("jitendra","Pilani Sector 10");
		
		staticVar obj1 = new staticVar("jitendra joshi","Pilani Sector 20 ");
		obj.getAddress();
		obj1.getAddress();



	}

}
