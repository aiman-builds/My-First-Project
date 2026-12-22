
import java.io.*;
import java.util.*;

public class Main {

    static final int LIMIT = 10000;

    // Bubble Sort
    static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - i - 1; j++) {
                if (a[j] > a[j + 1]) {
                    int t = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = t;
                }
            }
        }
    }

    // Selection Sort
    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[min]) min = j;
            }
            int t = a[i];
            a[i] = a[min];
            a[min] = t;
        }
    }

    // Insertion Sort
    static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;

            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    // Merge Sort
    static void mergeSort(int[] a, int left, int right) {
        if (left >= right) return;

        int mid = (left + right) / 2;
        mergeSort(a, left, mid);
        mergeSort(a, mid + 1, right);

        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            temp[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        }

        while (i <= mid) temp[k++] = a[i++];
        while (j <= right) temp[k++] = a[j++];

        for (int x = 0; x < temp.length; x++) {
            a[left + x] = temp[x];
        }
    }

    // Quick Sort
    static void quickSort(int[] a, int low, int high) {
        if (low >= high) return;

        int pivot = a[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (a[j] <= pivot) {
                i++;
                int t = a[i];
                a[i] = a[j];
                a[j] = t;
            }
        }

        int t = a[i + 1];
        a[i + 1] = a[high];
        a[high] = t;

        int p = i + 1;
        quickSort(a, low, p - 1);
        quickSort(a, p + 1, high);
    }

    // Heap Sort
    static void heapify(int[] a, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && a[left] > a[largest]) {
            largest = left;
        }

        if (right < n && a[right] > a[largest]) {
            largest = right;
        }

        if (largest != i) {
            int t = a[i];
            a[i] = a[largest];
            a[largest] = t;
            heapify(a, n, largest);
        }
    }

    static void heapSort(int[] a) {
        int n = a.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(a, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            int t = a[0];
            a[0] = a[i];
            a[i] = t;
            heapify(a, i, 0);
        }
    }

    // Binary Search
    static int binarySearch(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (a[mid] == target) return mid;
            if (a[mid] < target) low = mid + 1;
            else high = mid - 1;
        }

        return -1;
    }

    // Binary Search Tree
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node insert(Node root, int value) {
        if (root == null) return new Node(value);

        if (value < root.data) {
            root.left = insert(root.left, value);
        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    static boolean bstSearch(Node root, int target) {
        while (root != null) {
            if (root.data == target) return true;

            if (target < root.data) {
                root = root.left;
            } else {
                root = root.right;
            }
        }

        return false;
    }

    // Read integer values from first CSV column
    static int[] readCSV(String file) throws Exception {
        ArrayList<Integer> values = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        boolean header = true;

        while ((line = br.readLine()) != null) {
            if (header) {
                header = false;
                continue;
            }

            String[] parts = line.split(",", -1);

            try {
                int value = (int) Double.parseDouble(parts[0].trim());
                values.add(value);
            } catch (Exception e) {
                // Skip invalid values
            }
        }

        br.close();

        int size = Math.min(values.size(), LIMIT);
        int[] result = new int[size];

        for (int i = 0; i < size; i++) {
            result[i] = values.get(i);
        }

        return result;
    }

    // Save sorted data into CSV
    static void saveCSV(String name, int[] a) throws Exception {
        PrintWriter out = new PrintWriter(new FileWriter(name));
        out.println("Time");

        for (int value : a) {
            out.println(value);
        }

        out.close();
    }

    // Read saved sorted CSV file
    static int[] readSortedCSV(String file) throws Exception {
        ArrayList<Integer> values = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        br.readLine(); // Skip header

        while ((line = br.readLine()) != null) {
            values.add(Integer.parseInt(line.trim()));
        }

        br.close();

        int[] result = new int[values.size()];

        for (int i = 0; i < values.size(); i++) {
            result[i] = values.get(i);
        }

        return result;
    }

    // Run and measure sorting algorithms
    static void runSort(String name, int[] original, int method)
            throws Exception {

        int[] a = original.clone();
        long start = System.nanoTime();

        switch (method) {
            case 1: bubbleSort(a); break;
            case 2: selectionSort(a); break;
            case 3: insertionSort(a); break;
            case 4: mergeSort(a, 0, a.length - 1); break;
            case 5: quickSort(a, 0, a.length - 1); break;
            case 6: heapSort(a); break;
        }

        long end = System.nanoTime();
        double ms = (end - start) / 1_000_000.0;

        saveCSV(name + ".csv", a);

        System.out.printf("%-18s %.3f ms%n", name, ms);
    }

    public static void main(String[] args) throws Exception {

        String file = "creditcard.csv";

        int[] data = readCSV(file);

        if (data.length == 0) {
            System.out.println("Dataset not found or empty!");
            return;
        }

        System.out.println("Records loaded: " + data.length);
        System.out.println("\nSORTING RESULTS");

        runSort("BubbleSort", data, 1);
        runSort("SelectionSort", data, 2);
        runSort("InsertionSort", data, 3);
        runSort("MergeSort", data, 4);
        runSort("QuickSort", data, 5);
        runSort("HeapSort", data, 6);

        // Binary Search using saved sorted CSV file
        System.out.println("\nSEARCHING RESULTS");

        long start = System.nanoTime();

        int[] sorted = readSortedCSV("MergeSort.csv");
        int target = sorted[sorted.length / 2];
        int position = binarySearch(sorted, target);

        long end = System.nanoTime();

        System.out.println("Binary Search: " +
                (position >= 0 ? "Found" : "Not Found"));

        System.out.printf("Binary Search + File Reading Time: %.3f ms%n",
                (end - start) / 1_000_000.0);

        // BST Build + Search
        start = System.nanoTime();

        Node root = null;

        for (int value : data) {
            root = insert(root, value);
        }

        boolean found = bstSearch(root, target);

        end = System.nanoTime();

        System.out.println("BST Search: " +
                (found ? "Found" : "Not Found"));

        System.out.printf("BST Build + Search Time: %.3f ms%n",
                (end - start) / 1_000_000.0);

        System.out.println("\nProject completed!");
    }
}
