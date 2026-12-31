import java.util.Scanner;

public class codefile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] original = arr.clone();

        int target = sc.nextInt();
        int k = sc.nextInt();

        // (a) Two Pointers: Time O(N), Space O(1)
        int left = 0, right = n - 1;
        boolean found = false;
        int a = 0, b = 0;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                a = arr[left];
                b = arr[right];
                found = true;
                break;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        if (found) {
            System.out.println("Pair: " + a + " " + b);
        } else {
            System.out.println("Pair: Not Found");
        }

        // (b) Remove duplicates: Time O(N), Space O(1)
        int uniqueCount = 0;

        for (int fast = 0; fast < n; fast++) {
            if (uniqueCount == 0 || arr[fast] != arr[uniqueCount - 1]) {
                arr[uniqueCount] = arr[fast];
                uniqueCount++;
            }
        }

        System.out.print("Unique (" + uniqueCount + "):");
        for (int i = 0; i < uniqueCount; i++) {
            System.out.print(" " + arr[i]);
        }
        System.out.println();

        // (c) Sliding Window: Time O(N), Space O(1)
        long windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += original[i];
        }

        long maxSum = windowSum;

        for (int i = k; i < n; i++) {
            windowSum += original[i] - original[i - k];

            if (windowSum > maxSum) {
                maxSum = windowSum;
            }
        }

        System.out.println("Max Window Sum: " + maxSum);

        sc.close();
    }
}