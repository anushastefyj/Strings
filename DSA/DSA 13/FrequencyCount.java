import java.util.*;

public class FrequencyCount {
    public static void main(String[] args) {

        int[] input = {30, 10, 20, 30, 10, 20, 20, 10};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : input) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "->" + entry.getValue());
        }
    }
}
