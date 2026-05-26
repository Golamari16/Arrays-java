import java.util.Scanner;

public class recursionfact {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find its factorial : ");
        int n = sc.nextInt();
        int result = factorial(n);
        System.out.println("factorial of " + n + "is " + result);
    }

    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else
            return n * factorial(n - 1);
    }
}

