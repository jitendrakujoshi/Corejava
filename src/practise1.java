
public class practise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Payment $100 paid";
		System.out.println(str.length());
		System.out.println(str.toUpperCase());
		String name = "JAVA";
		System.out.println(name.toLowerCase());
		String name1 = "jitendra";
		System.out.println(name1.toUpperCase());
		System.out.println(name1.charAt(2));
		
		String s1 = "Java";
		String s2 = "Java page";

		System.out.println(!s1.equals(s2));
		
		
		
		 String firstName = "Jitendra";
	        String lastName = "Kumar";

	        String fullName = firstName + " " + lastName;

	        System.out.println(firstName+" +  "+lastName+" = "+fullName);
	        
	        
	        String name11 = "Jitendra";

	        for (int i = name11.length() - 1; i >= 0; i--) {
	            System.out.print(name11.charAt(i));
	        }
		
	}

}
