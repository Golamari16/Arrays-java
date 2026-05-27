public class MatrixMultiplication {
    public static void main(String[] args) {
        int[][] A = {{3, 6}, {2, 0}, {1, 5}};
        int[][] B = {{7, 1}, {0, 3}};
        if (A[0].length != B.length) {
            System.out.println("matrix multiplication failed");
        } else {
            multiplyMatrices(A, B);
        }
    }

    public static void multiplyMatrices(int[][] A, int[][] B) {
        int[][] C = new int[A.length][B[0].length];
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[0].length; j++) {
                int sum = 0;
                for (int k = 0; k < A[0].length; k++) {
                    sum += A[i][k] * B[k][j];
                }
                C[i][j] = sum;
            }
        }
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[0].length; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
}