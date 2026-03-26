package Matrix;

public class Max {
    public static void main(String[] args) {
        int[][] matrix = {
            {1,2,3},
            {2,3,4},
            {5,6,7}
        };

        int max = matrix[0][0];

        for(int i = 0; i<matrix.length; i++){
            for(int j = 0; j<matrix[0].length;j++){
                if(matrix[i][j]>max){
                    max = matrix[i][j];
                }
            }
        }

        System.out.println(max);
    }
}
