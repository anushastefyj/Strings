import java.util.*;

public class Task03 {
    public static void main(String[] args) {

        String[] arr = {"ant", "bat", "eat", "ten", "tea", "nat", "ate"};
        Map<String, List<String>> map = new HashMap<>();

        for (String s : arr) {
            char[] c = s.toCharArray();
            Arrays.sort(c);
            String str = new String(c);

            if (map.containsKey(str)) {
                map.get(str).add(s);
            } else {
                List<String> list = new ArrayList<>();
                list.add(s);
                map.put(str, list);
            }
        }

        System.out.println(map);
    }
}
