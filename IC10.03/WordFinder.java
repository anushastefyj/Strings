import java.util.Scanner;public class WordFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = scanner.nextLine();
        scanner.close();       
        System.out.println("Sentence: " + sentence);        
        String largest = findLargestWord(sentence);
        String smallest = findSmallestWord(sentence);        
        System.out.println("Largest word: " + largest);
        System.out.println("Smallest word: " + smallest);
    }
    public static String findLargestWord(String sentence) {
        String[] words = sentence.split("\\s+");
        String largest = words[0];
        for (String word : words) {
            if (word.length() > largest.length()) {
                largest = word;
            }
        }
        return largest;
    }
    public static String findSmallestWord(String sentence) {
        String[] words = sentence.split("\\s+");
        String smallest = words[0];
        for (String word : words) {
            if (word.length() < smallest.length()) {
                smallest = word;
            }
        }
        return smallest;
    }
}