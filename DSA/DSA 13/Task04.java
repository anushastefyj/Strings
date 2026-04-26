import java.util.*;

public class Task04 {
    public static void main(String[] args) {
        String str = "Mississippi";
        HashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char i : str.toCharArray()) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        for (char i : map.keySet()) {
            System.out.println(i + "=" + map.get(i));
        }
    }
}