package Matrix;

import java.util.Arrays;

public class Transpose {
    public static void main(String[] args) {
        int[][] matrix = {
            {1,2,3},
            {2,3,4},
            {5,6,7}
    };

    int[][] transMat = new int[matrix[0].length][matrix.length];

    for(int i = 0; i<matrix.length; i++){
            for(int j = 0; j<matrix[0].length;j++){
                transMat[j][i] = matrix[i][j];
            }
    }

    for(int[] arr : transMat){
        System.out.println(Arrays.toString(arr));
    }
    }
}
