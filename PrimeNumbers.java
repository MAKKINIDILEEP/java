// Sum of all even Fibonacci terms up to N
import java.util.Scanner;

public class FibonacciEvenSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter range N: ");
        int n = sc.nextInt();

        int a = 0, b = 1, sum = 0;
        System.out.print("Even Fibonacci terms: ");
        while (a <= n) {
            if (a % 2 == 0) {
                System.out.print(a + " ");
                sum += a;
            }
            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println("\nSum: " + sum);
        sc.close();
    }
}