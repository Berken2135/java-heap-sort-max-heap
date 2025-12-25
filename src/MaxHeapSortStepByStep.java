import java.util.Arrays;

public class MaxHeapSortStepByStep {

    // Heapify a subtree rooted with node i, n is size of heap
    public static void heapify(int[] arr, int n, int i) {
        int largest = i; // Initialize largest as root
        int left = 2 * i + 1; // left child
        int right = 2 * i + 2; // right child

        // If left child is larger than root
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        // If right child is larger than largest so far
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        // If largest is not root
        if (largest != i) {
            System.out.println("Swap " + arr[i] + " and " + arr[largest]);
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            System.out.println("After swapping: " + Arrays.toString(arr));

            // Recursively heapify the affected sub-tree
            heapify(arr, n, largest);
        }
    }

    // Main function to do heapsort
    public static void heapSort(int[] arr) {
        int n = arr.length;

        System.out.println("Building Max Heap:");
        // Build heap (rearrange array)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        System.out.println("Max Heap built: " + Arrays.toString(arr));
        System.out.println();

        // One by one extract an element from heap
        for (int i = n - 1; i > 0; i--) {
            System.out.println("Swap root " + arr[0] + " with element " + arr[i]);
            // Move current root to end
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            System.out.println("After swapping root with last: " + Arrays.toString(arr));

            // call max heapify on the reduced heap
            heapify(arr, i, 0);
            System.out.println("Heap after heapify: " + Arrays.toString(arr));
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[] arr = {76,21, 5, 57,12,50,20,93,20 };

        System.out.println("Original array:");
        System.out.println(Arrays.toString(arr));
        System.out.println();

        heapSort(arr);

        System.out.println("Sorted array:");
        System.out.println(Arrays.toString(arr));
    }
}
