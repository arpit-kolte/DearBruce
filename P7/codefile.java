import java.util.Scanner;

public class codefile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] original = new int[n];

        for (int i = 0; i < n; i++) {
            original[i] = sc.nextInt();
        }

        // Bubble Sort
        int[] bubble = original.clone();
        int bubbleComparisons = 0;
        int bubbleSwaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                bubbleComparisons++;

                if (bubble[j] > bubble[j + 1]) {
                    int temp = bubble[j];
                    bubble[j] = bubble[j + 1];
                    bubble[j + 1] = temp;

                    bubbleSwaps++;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        // Selection Sort
        int[] selection = original.clone();
        int selectionComparisons = 0;
        int selectionSwaps = 0;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                selectionComparisons++;

                if (selection[j] < selection[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                int temp = selection[i];
                selection[i] = selection[minIndex];
                selection[minIndex] = temp;

                selectionSwaps++;
            }
        }

        // Insertion Sort
        int[] insertion = original.clone();
        int insertionComparisons = 0;
        int insertionShifts = 0;

        for (int i = 1; i < n; i++) {
            int key = insertion[i];
            int j = i - 1;

            while (j >= 0) {
                insertionComparisons++;

                if (insertion[j] > key) {
                    insertion[j + 1] = insertion[j];
                    insertionShifts++;
                    j--;
                } else {
                    break;
                }
            }

            insertion[j + 1] = key;
        }

        // Print sorted array
        System.out.print("Sorted: ");
        for (int i = 0; i < n; i++) {
            System.out.print(insertion[i]);
            if (i < n - 1) System.out.print(" ");
        }
        System.out.println();

        System.out.println("Bubble: comparisons=" + bubbleComparisons
                + ", swaps=" + bubbleSwaps);

        System.out.println("Selection: comparisons=" + selectionComparisons
                + ", swaps=" + selectionSwaps);

        System.out.println("Insertion: comparisons=" + insertionComparisons
                + ", shifts=" + insertionShifts);

        sc.close();
    }
}