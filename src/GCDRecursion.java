import java.util.Scanner;

public class GCDRecursion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number  : ");
        int a = sc.nextInt();
        System.out.println("Enter a number  : ");
        int b = sc.nextInt();
        int result=gcd(a,b);
        System.out.println("GCD of "+a+","+b+" is "+result);
    }

    public static int gcd(int a,int b) {
        if(b==0){
            return a;
        }
        else
            return gcd(b,a%b);
    }
}
