import java.util.Scanner;

public class codefile {

    static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    static int sumOfDigits(int n) {
        if (n == 0) {
            return 0;
        }
        return n % 10 + sumOfDigits(n / 10);
    }

    // Power with long
    static long power(long b, int e) {
        if (e == 0) {
            return 1;
        }
        return b * power(b, e - 1);
    }

    // Overloaded power with double
    static double power(double b, int e) {
        if (e == 0) {
            return 1.0;
        }
        return b * power(b, e - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long b = sc.nextLong();
        int e = sc.nextInt();

        System.out.println("Factorial: " + factorial(n));
        System.out.println("Fibonacci: " + fibonacci(n));
        System.out.println("Sum of Digits: " + sumOfDigits(n));
        System.out.println("Power: " + power(b, e));

        System.out.print("Trace: ");

        if (n == 0) {
            System.out.print("fact(0)");
        } else {
            for (int i = n; i >= 1; i--) {
                System.out.print("fact(" + i + ")");
                if (i > 1) {
                    System.out.print(" -> ");
                }
            }
        }

        System.out.println();
        sc.close();
    }
}