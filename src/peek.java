import java.util.Scanner;

public class peek {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter the elements of the array : ");
        for(int i=0;i<size;i++) {
            arr[i] = sc.nextInt();
        }
        int peek;
        for(int i=1;i<arr.length-1;i++){
            if(arr[i]>arr[i-1]&&arr[i]>arr[i+1]){
                System.out.println(arr[i] +"is the peek element" );
                break;
            }
        }
    }
}
