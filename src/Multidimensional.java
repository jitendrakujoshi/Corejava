
public class Multidimensional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
//		int a[][] = new int [2][2];
//		a[0][0]=2;
//		a[0][1]=3;
//		a[1][0]=8;
//		a[1][1]=5;
//		System.out.println(a[1][0]);
//		
		
		 int abc[][] = {
		            {2, 4, 5},
		            {3, 6, 0},
		            {1, 2, 9}
		        };

		        // Step 1: find minimum element
		        int min = abc[0][0];
		        int minColumn = 0;

		        for (int i = 0; i < 3; i++) {
		            for (int j = 0; j < 3; j++) {
		                if (abc[i][j] < min) {
		                    min = abc[i][j];
		                    minColumn = j;
		                }
		            }
		        }

		        // Step 2: find maximum element in that column
		        int max = abc[0][minColumn];

		        int k = 0;
		        while (k < 3) {
		            if (abc[k][minColumn] > max) {
		                max = abc[k][minColumn];
		            }
		            k++;   // ⭐ VERY IMPORTANT
		        }

		        System.out.println(max);
		    
	}

}
