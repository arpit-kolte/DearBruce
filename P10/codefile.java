import java.util.Scanner;

public class codefile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Kadane's Algorithm: Time O(N), Space O(1)
        int currentSum = arr[0];
        int maxSum = arr[0];

        int start = 0;
        int bestStart = 0;
        int bestEnd = 0;

        for (int i = 1; i < n; i++) {
            if (currentSum < 0) {
                currentSum = arr[i];
                start = i;
            } else {
                currentSum += arr[i];
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                bestStart = start;
                bestEnd = i;
            }
        }

        System.out.println("Max Sum: " + maxSum);
        System.out.println("Start: " + bestStart);
        System.out.println("End: " + bestEnd);

        sc.close();
    }
}