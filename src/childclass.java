

public class childclass extends parentclass {

    public void bark() {
        System.out.println("Dog is barking");
    }

    public static void main(String[] args) {

    	childclass d = new childclass();

        d.eat();   // Parent class method
        d.bark();  // Child class method
        d.colour();
        
        
        
        
       
                String s1 = "Java";
                String s2 = "Java";

                if (s1.equals(s2)) {
                    System.out.println("Jitendra Kumar Joshi");
                } else {
                    System.out.println("Strings are not equal");
                }
    }
}