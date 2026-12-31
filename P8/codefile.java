import java.util.Scanner;

public class codefile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int key = sc.nextInt();

        // Linear Search: Time O(N), Space O(1)
        int linearIndex = -1;
        int linearComparisons = 0;

        for (int i = 0; i < n; i++) {
            linearComparisons++;
            if (arr[i] == key) {
                linearIndex = i;
                break;
            }
        }

        // Binary Search: Time O(log N), Space O(1)
        int low = 0, high = n - 1;
        int binaryIndex = -1;
        int binaryComparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            binaryComparisons++;

            if (arr[mid] == key) {
                binaryIndex = mid;
                break;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Linear Search: index " + linearIndex +
                           ", comparisons " + linearComparisons);
        System.out.println("Binary Search: index " + binaryIndex +
                           ", comparisons " + binaryComparisons);

        sc.close();
    }
}