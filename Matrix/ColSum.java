package Matrix;

import java.util.Arrays;

public class ColSum {
    public static void main(String[] args) {
        int[][] matrix = {
            {1,2,3,4},
            {2,3,4,1},
            {5,6,7,1}
        };

        int[] result = new int[matrix[0].length];

       

        for(int j = 0; j<matrix[0].length; j++){
             int sum = 0;
             for(int i = 0; i<matrix.length;i++){
                sum += matrix[i][j];
                result[j] = sum;
             }
        }

        System.out.print(Arrays.toString(result));
    }
}
