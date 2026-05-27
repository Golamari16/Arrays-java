import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("type number of rows: ");
        int rows=sc.nextInt();
        System.out.println("type number of cols: ");
        int columns=sc.nextInt();
        int[][] matrix= new int[rows][columns];
        System.out.println("enter the elements : ");
        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<columns;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        int sum=findsum(matrix);
        System.out.println("sum of the elements is "+sum);
    }

    public static int findsum(int[][] matrix ) {
        int sum=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                sum+=matrix[i][j];
            }
        }
        return sum;
    }
}


