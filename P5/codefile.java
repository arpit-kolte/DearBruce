import java.util.Scanner;

public class codefile {

    // Time Complexity: O(N)
    static String fizzBuzz(int n) {
        StringBuilder result = new StringBuilder();

        for (int i = 1; i <= n; i++) {
            if (i > 1) result.append(" ");

            if (i % 3 == 0 && i % 5 == 0) {
                result.append("FizzBuzz");
            } else if (i % 3 == 0) {
                result.append("Fizz");
            } else if (i % 5 == 0) {
                result.append("Buzz");
            } else {
                result.append(i);
            }
        }

        return result.toString();
    }

    // Time Complexity: O(M * sqrt(M))
    static String primes(int m) {
        StringBuilder result = new StringBuilder();

        for (int num = 2; num <= m; num++) {
            boolean isPrime = true;

            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                if (result.length() > 0) result.append(" ");
                result.append(num);
            }
        }

        return result.length() == 0 ? "None" : result.toString();
    }

    // Time Complexity: O(log M), because Fibonacci terms grow exponentially
    static String fibonacci(int m) {
        StringBuilder result = new StringBuilder();

        int a = 0;
        int b = 1;

        while (a <= m) {
            if (result.length() > 0) result.append(" ");
            result.append(a);

            int next = a + b;
            a = b;
            b = next;
        }

        return result.toString();
    }

    // Time Complexity: O(M * log M)
    static String armstrong(int m) {
        StringBuilder result = new StringBuilder();

        for (int num = 1; num <= m; num++) {
            int temp = num;
            int digits = String.valueOf(num).length();
            int sum = 0;

            while (temp > 0) {
                int digit = temp % 10;
                int power = 1;

                for (int i = 0; i < digits; i++) {
                    power *= digit;
                }

                sum += power;
                temp /= 10;
            }

            if (sum == num) {
                if (result.length() > 0) result.append(" ");
                result.append(num);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        System.out.println("FizzBuzz: " + fizzBuzz(n));
        System.out.println("Primes: " + primes(m));
        System.out.println("Fibonacci: " + fibonacci(m));
        System.out.println("Armstrong: " + armstrong(m));

        sc.close();
    }
}