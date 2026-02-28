public class Numberpattern {

    public static void main(String[] args) {

        int num = 1;

        for (int i = 1; i <= 4; i++) {

            for (int j = 1; j <= i; j++) {
                if (num <= 10) {
                    System.out.print(num + "  ");
                    num++;
                }
            }
            System.out.println();
        }
        
        
//           // Star pattern

              for (int i = 1; i <= 5; i++) {

                    for (int j = 1; j <= 5; j++) {
                        System.out.print("*  ");
                   }
                   System.out.println();
                   }
//                
//                
              
    }
}
