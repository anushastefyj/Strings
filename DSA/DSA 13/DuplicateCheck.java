import java.util.*;

public class DuplicateCheck {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 20, 40, 50, 10};

        HashSet<Integer> set = new HashSet<>();
        boolean hasDuplicate = false;

        for (int num : arr) {
            if (set.contains(num)) {
                hasDuplicate = true;
                break;
            } else {
                set.add(num);
            }
        }

        if (hasDuplicate) {
            System.out.println("It contains duplicate");
        } else {
            System.out.println("No duplicate");
        }
    }
}
 
