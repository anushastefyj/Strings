import java.util.*;

public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{ map.get(complement), i };
            }

            map.put(nums[i], i);
        }

        return new int[]{ -1, -1 }; // if no pair found
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;

        int[] result = twoSum(arr, target);

        if (result[0] != -1) {
            System.out.println("Indexes: " + result[0] + " and " + result[1]);
            System.out.println("Values: " + arr[result[0]] + " + " + arr[result[1]]);
        } else {
            System.out.println("No pair found");
        }
    }
}

