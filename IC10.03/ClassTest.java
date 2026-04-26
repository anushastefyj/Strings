import java.util.Collection;
import java.util.ArrayList;
public class ClassTest {
    public static void main(String[] args) {
        Collection<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("Elements in the list: " + list);
        System.out.println("Size of the list: " + list.size());
    }
}
