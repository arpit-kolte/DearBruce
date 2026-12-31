import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        double d = sc.nextDouble();

        double widened = n;
        int narrowed = (int) d;
        int sumAsInt = (int) (n + d);
        byte byteValue = (byte) n;

        System.out.printf("Widened: %.2f%n", widened);
        System.out.printf("Narrowed: %d%n", narrowed);
        System.out.printf("Sum as int: %d%n", sumAsInt);
        System.out.printf("Byte: %d%n", byteValue);

        sc.close();
    }
}