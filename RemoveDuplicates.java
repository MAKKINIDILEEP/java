// Find max and min in an array
import java.util.Arrays;

public class MaxMinArray {
    public static void main(String[] args) {
        int[] arr = {3, 1, 7, 2, 9, 4, 6};
        int max = arr[0], min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
            if (arr[i] < min) min = arr[i];
        }

        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }
}