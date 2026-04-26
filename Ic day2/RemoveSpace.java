import java.util.Scanner;

public class RemoveSpace{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine().toLowerCase();
        String noSpaces = input.replaceAll("\\s+", "");
        int vowels = 0;
        int consonants = 0;
        for (int i = 0; i < noSpaces.length(); i++) {
            char ch = noSpaces.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        System.out.println("String without whitespace: " + noSpaces);
        System.out.println("Number of vowels: " + vowels);
        System.out.println("Number of consonants: " + consonants);
        scanner.close();
}}
