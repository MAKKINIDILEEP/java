// Remove duplicates from array using LinkedHashSet (preserves order)
import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 3, 4, 1, 5, 2};
        System.out.println("Original: " + Arrays.toString(arr));

        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int x : arr) set.add(x);

        System.out.print("Without duplicates: ");
        for (int x : set) System.out.print(x + " ");
    }
}