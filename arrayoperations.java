import java.util.Scanner;

public class arrayoperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            arrayoperations(sc);
        }
    }

    public static void arrayoperations(Scanner sc) {
        System.out.println();
        System.out.println("Array Operations:");
        System.out.println("1. Searching");
        System.out.println("2. Sorting");
        System.out.println("3. Deletion");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
        int arrayChoice = sc.nextInt();

        switch (arrayChoice) {
            case 1:
                arraySearch(sc);
                break;
            case 2:
                arraySorting(sc);
                break;
            case 3:
                arrayDeletion(sc);
                break;
            case 4:
                System.out.println("Exiting...");
                sc.close(); // Close scanner on exit
                System.exit(0);
            default:
                System.out.println("Invalid choice!");
        }
    }

    public static void arraySearch(Scanner sc) {
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        
        System.out.println("Searching Menu:");
        System.out.println("1. Binary Search");
        System.out.println("2. Linear Search");
        System.out.print("Enter your choice: ");
        int searchChoice = sc.nextInt();
        
        System.out.print("Enter the value to search for: ");
        int target = sc.nextInt(); // Prompt for target value

        switch (searchChoice) {
            case 1:
                int binaryResult = binarySearch(arr, target);
                displaySearchResult(binaryResult);
                break;
            case 2:
                int linearResult = linearSearch(arr, target);
                displaySearchResult(linearResult);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    public static void displaySearchResult(int result) {
        if (result == -1) {
            System.out.println("Element not found.");
        } else {
            System.out.println("Element is found: "  );
        }
    }

    // Binary Search Method
    public static int binarySearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid] == target) {
                return mid;
            }
            if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    // Linear Search Method
    public static int linearSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }


    // Sorting methods (Selection, Bubble, Insertion Sort)
    public static void arraySorting(Scanner sc) {
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Sorting Menu:");
        System.out.println("1. Selection Sort");
        System.out.println("2. Bubble Sort");
        System.out.println("3. quick sort");
        System.out.println("4. Back to Array Menu");
        System.out.print("Enter your choice: ");
        int sortChoice = sc.nextInt();

        switch (sortChoice) {
            case 1:
                selectionSort(arr);
                break;
            case 2:
                bubbleSort(arr);
                break;
            
                case 3:

                quickSort(arr, 0, arr.length - 1);

                break;
            case 4:
                return;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        System.out.println("Sorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Selection Sort
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Swap the found minimum element with the first element
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
        System.out.println("Selection Sort completed.");
    }

    // Bubble Sort
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("Bubble Sort completed.");
    }

    // quick sort
    
    
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    // Partition method
    private static int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1; // Index of smaller element

        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                swap(array, i, j);
            }
        }
        swap(array, i + 1, high);
        return i + 1; // Return the partition index
    }

    // Swap method
    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    // Deletion methods
    public static void arrayDeletion(Scanner sc) {
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Deletion Menu:");
        System.out.println("1. Delete from Beginning");
        System.out.println("2. Delete from End");
        System.out.println("3. Delete from Specific Position");
        System.out.println("4. Back to Array Menu");
        System.out.print("Enter your choice: ");
        int deleteChoice = sc.nextInt();

        switch (deleteChoice) {
            case 1:
                arr = deleteFromBeginning(arr, size);
                size--; // Reduce the array size by one after deletion
                break;
            case 2:
                arr = deleteFromEnd(arr, size);
                size--; // Reduce the array size by one after deletion
                break;
            case 3:
                System.out.print("Enter the position to delete (1-based index): ");
                int position = sc.nextInt();
                if (position >= 1 && position <= size) {
                    arr = deleteFromPosition(arr, size, position - 1); // Pass 0-based index
                    size--; // Reduce the array size by one after deletion
                } else {
                    System.out.println("Invalid position!");
                }
                break;
            case 4:
                return;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        // Display the updated array
        if (size > 0) {
            System.out.println("Updated array:");
            for (int i = 0; i < size; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        } else {
            System.out.println("Array is empty after deletion.");
        }
    }

    // Delete element from the beginning
    public static int[] deleteFromBeginning(int[] arr, int size) {
        if (size == 0) {
            System.out.println("Array is already empty.");
            return arr;
        }
        int[] newArr = new int[size - 1];
        for (int i = 1; i < size; i++) {
            newArr[i - 1] = arr[i];
        }
        System.out.println("Element deleted from the beginning.");
        return newArr;
    }

    // Delete element from the end
    public static int[] deleteFromEnd(int[] arr, int size) {
        if (size == 0) {
            System.out.println("Array is already empty.");
            return arr;
        }
        int[] newArr = new int[size - 1];
        for (int i = 0; i < size - 1; i++) {
            newArr[i] = arr[i];
        }
        System.out.println("Element deleted from the end.");
        return newArr;
    }

    // Delete element from a specific position
    public static int[] deleteFromPosition(int[] arr, int size, int position) {
        if (size == 0) {
            System.out.println("Array is already empty.");
            return arr;
        }
        int[] newArr = new int[size - 1];
        for (int i = 0, j = 0; i < size; i++) {
            if (i != position) {
                newArr[j++] = arr[i];
            }
        }
        System.out.println("Element deleted from position " + (position + 1) + ".");
        return newArr;
    }
}

    
