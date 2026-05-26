import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter the elements of the array : ");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter element to search: ");
        int element=sc.nextInt();
        boolean flag=binarySearch(arr,size,element);
        if(flag==true)
            System.out.println("element found");
        else System.out.println("element not found");
    }
    public static boolean binarySearch(int[] arr,int n,int key){
        Arrays.sort(arr);
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==key){
                return true;
            }
            else if(arr[mid]<key){
                low=mid+1;
            }
            else if(arr[mid]>key){
                high=mid-1;
            }
        }
        return false;

    }
}
