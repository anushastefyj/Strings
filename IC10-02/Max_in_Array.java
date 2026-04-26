public class Max_in_Array {
    // Find Maximum
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max)
                max = num;
        }
        return max;
    }
    // Find Minimum
    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int num : arr) {
            if (num < min)
                min = num;
        }
        return min;
    }
    // Find Total
    public static int findTotal(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }
    // Find Average
    public static double findAverage(int[] arr) {
        return (double) findTotal(arr) / arr.length;
    }
    // Main Method
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("Max: " + findMax(arr));
        System.out.println("Min: " + findMin(arr));
        System.out.println("Total: " + findTotal(arr));
        System.out.println("Average: " + findAverage(arr));
    }
}
