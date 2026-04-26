import java.util.Scanner;

public class Wordcount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        input = input.trim();
        if (input.isEmpty()) {
            System.out.println("Number of words: 0");
        } else {
            String[] words = input.split("\\s+"); // \s+ matches one or more whitespace characters
            System.out.println("Number of words: " + words.length);
        }
        scanner.close();
}
}