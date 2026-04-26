import java.util.Scanner;

public class Extract {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine().toLowerCase();
        int vowels = 0;
        int consonants = 0;
        String vowelsStr = "";    
        String consonantsStr = "";
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                    vowelsStr += ch;       
                } else {
                    consonants++;
                    consonantsStr += ch;   
                }
            }
        }
        System.out.println("Number of vowels: " + vowels);
        System.out.println("Vowels extracted: " + vowelsStr);
        System.out.println("Number of consonants: " + consonants);
        System.out.println("Consonants extracted: " + consonantsStr);
        scanner.close();
    }
}
