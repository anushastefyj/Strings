import java.util.Scanner;

public class Min_in_Array {

    // Method to find minimum element
    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int num : arr) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter comma separated integers:");
        String input = sc.nextLine();
        // Split input by comma
        String[] strArr = input.split(",");
        // Convert to integer array
        int[] arr = new int[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            arr[i] = Integer.parseInt(strArr[i].trim());
        }
        // Find and print minimum
        System.out.println("Minimum element = " + findMin(arr));
        sc.close();
    }
}
