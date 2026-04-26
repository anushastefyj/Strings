import java.util.*;

public class Greedymethod {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of items:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the chocolate prices:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the amount:");
        int amount = sc.nextInt();

        Arrays.sort(arr);

        int count = 0;
        int sum = 0;

        for (int price : arr) {
            sum += price;
            if (sum <= amount) {
                count++;
            } else {
                break;
            }
        }

        System.out.println("Maximum chocolates bought: " + count);
        System.out.println("Remaining amount: " + (amount - sum + (count > 0 ? arr[count - 1] : 0)));
    }
}
