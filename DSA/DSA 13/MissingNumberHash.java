import java.util.HashSet;

public class MissingNumberHash {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 6, 9};

        HashSet<Integer> set = new HashSet<>();

        int max = 0;

        // Add to set and find max
        for (int num : arr) {
            set.add(num);
            if (num > max) max = num;
        }

        System.out.print("Missing numbers: ");

        // Check from 0 to max
        for (int i = 0; i <= max; i++) {
            if (!set.contains(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
