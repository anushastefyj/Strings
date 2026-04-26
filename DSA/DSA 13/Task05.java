import java.util.*;

public class Task05 {
    public static void main(String[] args) {
        String str = "Java java JAVA Code coDe";

        // convert to lowercase
        str = str.toLowerCase();

        // split into words
        String[] arr = str.split(" ");

        // count frequency
        HashMap<String, Integer> map = new HashMap<>();
        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        // print result
        for (String s : map.keySet()) {
            System.out.println(s + "=" + map.get(s));
        }
    }
}
