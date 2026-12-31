import java.util.Scanner;

public class codefile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int p = sc.nextInt();

        switch (p) {

            case 1:
                // Star pyramid using nested for loops
                for (int i = 1; i <= n; i++) {
                    for (int j = 1; j <= n - i; j++) {
                        System.out.print(" ");
                    }

                    for (int j = 1; j <= 2 * i - 1; j++) {
                        System.out.print("*");
                    }

                    System.out.println();
                }
                break;

            case 2:
                // Diamond using while loops
                int i = 1;

                while (i <= n) {
                    int spaces = 1;
                    while (spaces <= n - i) {
                        System.out.print(" ");
                        spaces++;
                    }

                    int stars = 1;
                    while (stars <= 2 * i - 1) {
                        System.out.print("*");
                        stars++;
                    }

                    System.out.println();
                    i++;
                }

                i = n - 1;

                while (i >= 1) {
                    int spaces = 1;
                    while (spaces <= n - i) {
                        System.out.print(" ");
                        spaces++;
                    }

                    int stars = 1;
                    while (stars <= 2 * i - 1) {
                        System.out.print("*");
                        stars++;
                    }

                    System.out.println();
                    i--;
                }
                break;

            case 3:
                // Floyd's triangle using do-while loops
                int row = 1;
                int number = 1;

                do {
                    int col = 1;

                    do {
                        System.out.print(number);
                        if (col < row) {
                            System.out.print(" ");
                        }
                        number++;
                        col++;
                    } while (col <= row);

                    System.out.println();
                    row++;
                } while (row <= n);
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}