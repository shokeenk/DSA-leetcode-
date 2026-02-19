package Arrays;

import java.util.Arrays;

public class MergeSorted {
    public static void main(String[] args) {
        int[] num1 = {1, 2, 3, 0, 0, 0};
        int[] num2 = {2, 5, 6};
        int m = 3; // Number of valid elements in num1
        int n = num2.length;

        mergeSorted(num1, m, num2, n);
        System.out.println("Final Sorted Array: " + Arrays.toString(num1));
    }

    public static void mergeSorted(int[] num1, int m, int[] num2, int n) {
        int i = m - 1;        // pointer for num1
        int j = n - 1;        // pointer for num2
        int k = m + n - 1;    // pointer for merged array (end)

        // merge from the back
        while (i >= 0 && j >= 0) {
            if (num1[i] > num2[j]) {
                num1[k] = num1[i];
                i--;
            } else {
                num1[k] = num2[j];
                j--;
            }
            k--;
        }

        // Copy remaining elements from num2, if any
        while (j >= 0) {
            num1[k] = num2[j];
            j--;
            k--;
        }
    }
}
