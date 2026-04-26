public class Smallestword
{
    public static void main(String[] args) {
        String str = "Hello World from Java";
        String smallestWord = findSmallestWord(str);
        System.out.println("The smallest word is: " + smallestWord);
    }
    public static String findSmallestWord(String str) {
        String[] words = str.split(" ");
        String smallestWord = words[0];  
        for (String word : words) {
            if (word.length() < smallestWord.length()) {
                smallestWord = word;
            }
        }
        return smallestWord;
    }   
}
