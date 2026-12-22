import java.util.Scanner;

public class MergeSort {

    public static void mergesort(int[] A, int p, int r) {
        if (p >= r)
            return;

        int q = (p + r) / 2;

        mergesort(A, p, q);
        mergesort(A, q + 1, r);
        merge(A, p, q, r);
    }

    public static void merge(int[] A, int p, int q, int r) {

        int n1 = q - p + 1;
        int n2 = r - q;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++)
            L[i] = A[p + i];

        for (int j = 0; j < n2; j++)
            R[j] = A[q + j + 1];

        int i = 0, j = 0;

        for (int k = p; k <= r; k++) {

            if (i < n1 && j < n2) {

                if (L[i] <= R[j]) {
                    A[k] = L[i];
                    i++;
                } else {
                    A[k] = R[j];
                    j++;
                }

            } else if (i < n1) {

                A[k] = L[i];
                i++;

            } else {

                A[k] = R[j];
                j++;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements of the array: ");

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        mergesort(arr, 0, n - 1);

        System.out.println("Sorted array: ");

        for (int i = 0; i < n; i++)
            System.out.print(arr[i] + " ");

        sc.close();
    }
}