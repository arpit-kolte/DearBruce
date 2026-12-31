import java.util.Scanner;
import java.util.ArrayList;

public class codefile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];

        // Read matrix
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // Transpose
        System.out.println("Transpose:");
        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++) {
                System.out.print(a[i][j]);
                if (i < r - 1) System.out.print(" ");
            }
            System.out.println();
        }

        // Row sums
        System.out.print("Row Sums: ");
        for (int i = 0; i < r; i++) {
            int sum = 0;
            for (int j = 0; j < c; j++) {
                sum += a[i][j];
            }
            System.out.print(sum);
            if (i < r - 1) System.out.print(" ");
        }
        System.out.println();

        // Column sums
        System.out.print("Column Sums: ");
        for (int j = 0; j < c; j++) {
            int sum = 0;
            for (int i = 0; i < r; i++) {
                sum += a[i][j];
            }
            System.out.print(sum);
            if (j < c - 1) System.out.print(" ");
        }
        System.out.println();

        // A multiplied by A transpose
        System.out.println("A x AT:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++) {
                int sum = 0;

                for (int k = 0; k < c; k++) {
                    sum += a[i][k] * a[j][k];
                }

                System.out.print(sum);
                if (j < r - 1) System.out.print(" ");
            }
            System.out.println();
        }

        // Store even numbers in an ArrayList
        ArrayList<Integer> evenList = new ArrayList<>();

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (a[i][j] % 2 == 0) {
                    evenList.add(a[i][j]);
                }
            }
        }

        System.out.println("Even List: " + evenList);

        sc.close();
    }
}