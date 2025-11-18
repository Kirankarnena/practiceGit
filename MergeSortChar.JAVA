import java.util.Scanner;

public class MergeSortChar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the number of characters
        System.out.print("Enter the number of characters (N): ");
        int N = scanner.nextInt();

        // Read N characters
        System.out.println("Enter " + N + " individual characters:");
        char[] charArray = new char[N];
        for (int i = 0; i < N; i++) {
            charArray[i] = scanner.next().charAt(0);
        }

        // Perform merge sort
        mergeSort(charArray, 0, N - 1);

        // Display the sorted characters
        System.out.println("Characters in alphabetical order:");
        for (char c : charArray) {
            System.out.print(c + " ");
        }
    }

    // Merge Sort algorithm for characters
    private static void mergeSort(char[] arr, int left, int right) {
        if (left < right) {
            // Find the middle point
            int mid = (left + right) / 2;

            // Recursively sort the first and second halves
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            // Merge the sorted halves
            merge(arr, left, mid, right);
        }
    }

    // Merge two subarrays of arr[]
    private static void merge(char[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Create temporary arrays
        char[] leftArray = new char[n1];
        char[] rightArray = new char[n2];

        // Copy data to temporary arrays
        System.arraycopy(arr, left, leftArray, 0, n1);
        System.arraycopy(arr, mid + 1, rightArray, 0, n2);

        // Merge the temporary arrays

        // Initial indexes of the two subarrays
        int i = 0, j = 0;

        // Initial index of merged subarray
        int k = left;
        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
            } else {
                arr[k] = rightArray[j];
                j++;
            }
            k++;
        }


        while (i < n1) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }
}

