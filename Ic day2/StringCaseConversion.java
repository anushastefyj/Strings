import java.util.Scanner;

public class StringCaseConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        String upper = input.toUpperCase();
        String lower = input.toLowerCase();
        System.out.println("Original String: " + input);
        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);
        sc.close();
    }
}
