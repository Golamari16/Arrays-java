import java.util.Scanner;

public class SearchTargetElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Type number of rows: ");
        int rows = sc.nextInt();

        System.out.println("Type number of cols: ");
        int columns = sc.nextInt();

        int[][] matrix = new int[rows][columns];

        System.out.println("Enter the elements: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter target element: ");
        int target = sc.nextInt();

        findElement(matrix, target);

        sc.close();
    }

    public static void findElement(int[][] matrix, int target) {
        boolean found = false;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == target) {
                    System.out.println("Element found at row " + i + " and column " + j);
                    found = true;
                    return;
                }
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }
    }
}