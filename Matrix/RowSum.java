package Matrix;

import java.util.Arrays;

public class RowSum {
    public static void main(String[] args) {
        int[][] matrix = {
            {1,2,3},
            {2,3,4},
            {5,6,7}
        };

        int[] result = new int[matrix.length];

       

        for(int i = 0; i<matrix.length; i++){
             int sum = 0;
             for(int j = 0; j<matrix[0].length;j++){
                sum += matrix[i][j];
                result[i] = sum;
             }
        }

        System.out.print(Arrays.toString(result));
    }
}
