import java.util.Scanner;

public class SumOfFirstRLastC {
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
            for(int j=0;j<matrix[0].length;j++){
                sum+=matrix[0][j];
            }
            int lastcolumnindex=matrix[0].length-1;
        for(int i=1;i<matrix.length;i++){

                sum+=matrix[i][lastcolumnindex];

        }

        return sum;
    }
}
