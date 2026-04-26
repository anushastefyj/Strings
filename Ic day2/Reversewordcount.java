import java.util.Scanner;

public class Reversewordcount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        input = input.trim();
        if (input.isEmpty()) {
            System.out.println("Number of words: 0");
        } else {
            String[] words = input.split("\\s+"); 
            System.out.println("Number of words: " + words.length);
        }
        if (!input.isEmpty()) {
            String reversed = new StringBuilder(input).reverse().toString();
            System.out.println("Reversed sentence (letters): " + reversed);
        }

        scanner.close();
    }
}
