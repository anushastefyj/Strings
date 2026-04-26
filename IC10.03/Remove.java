import java.util.Scanner;

public class Remove {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string1:");
        String str = sc.nextLine();

        System.out.println("Enter string2:");
        String str2 = sc.nextLine();

        sc.close();

        for (char ch : str2.toCharArray()) {
            str = str.replace(Character.toString(ch), "");
        }

        System.out.println("String after removing characters of string2: " + str);
    }
}