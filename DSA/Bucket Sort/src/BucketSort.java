import java.util.*;

public class BucketSort {
    public static void main(String[] args) {
        int[] arr = {2, 5, 1, 4, 2, 10, 7, 8, 15, 12, 11, 18, 16, 14, 20};

        sort(arr);

        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }

    public static void sort(int[] arr) {
        Map<Integer, ArrayList<Integer>> bucket = new TreeMap<>();

        // Step 1: Distribute elements into buckets
        for (int num : arr) {
            int buck = num / 10;
            bucket.putIfAbsent(buck, new ArrayList<>());
            bucket.get(buck).add(num);
        }

        // Step 2: Sort each bucket individually
        for (ArrayList<Integer> list : bucket.values()) {
            Collections.sort(list);
        }

        // Step 3: Merge buckets in ascending order
        int indx = 0;
        for (int key : bucket.keySet()) {
            for (int val : bucket.get(key)) {
                arr[indx++] = val;
            }
        }
    }
}
