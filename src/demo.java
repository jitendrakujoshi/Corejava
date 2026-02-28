public class demo {

    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;
            int c = a / b;   // problem here
            System.out.println(c);
        }
        catch (Exception e) {
            System.out.println("Error aaya, but program safe hai ");
        }
        
        finally {
            System.out.println("Main hamesha chalunga");
        }

    }
}
