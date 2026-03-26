package Matrix;

public class Sum {
    public static void main(String[] args) {
        int[][] matrix = {
            {1,2,3},
            {2,3,4},
            {5,6,7}
        };

        int sum = 0;

        for(int i = 0; i<matrix.length; i++){
            for(int j = 0; j<matrix[0].length;j++){
                sum += matrix[i][j];
            }
        }

        System.out.println(sum);
    }
}
