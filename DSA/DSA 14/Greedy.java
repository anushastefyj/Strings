import java.util.*;
public class Greedy {
    public static void main(String[] args) {
        int[] arr = {3, 10, 6, 2, 1};
        int amount = 10;
        Arrays.sort(arr);
        int count = 0;
        for (int price : arr) {
            if (amount >= price) {
                amount -= price;
                count++;
            } else {
                break;
            }
        }
        System.out.println("Maximum chocolates bought: " + count);
        System.out.println("Remaining amount: " + amount);
    }
}
