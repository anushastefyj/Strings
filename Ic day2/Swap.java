 import java.util.Scanner;

public class Swap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = scanner.nextLine();
        if (str.length() < 2) {
            System.out.println("Swapped string: " + str);
        } else {
            String swapped = str.charAt(str.length() - 1)  
                            + str.substring(1, str.length() - 1)
                            + str.charAt(0);   

            System.out.println("Swapped string: " + swapped);
        }
        scanner.close();
    }
}
