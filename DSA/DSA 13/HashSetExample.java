import java.util.*;

public class HashSetExample {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 7, 8};

        HashSet<Integer> set = new HashSet<>();

        for (int i : arr) {
            set.add(i);
        }

        for (int j : arr2) {
            if (set.contains(j)) {
                System.out.println(j + " is present");
            } else {
                System.out.println(j + " is NOT present");
            }
        }
    }
}
