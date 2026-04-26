public class Largestword {
    public static void main(String[] args) {
        String str = "Hello World from Java";
        String largestWord = findLargestWord(str);
        System.out.println("The largest word is: " + largestWord);
    }
    public static String findLargestWord(String str) {
        String[] words = str.split(" ");
        String largestWord = "";
        
        for (String word : words) {
            if (word.length() > largestWord.length()) {
                largestWord = word;
            }
        }
        return largestWord;
    }
}