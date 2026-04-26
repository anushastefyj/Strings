public class Ascii {
    public static void main(String[] args) {
        String str = "Hello World from Java";
        for (char ch : str.toCharArray()) {
            int asciiValue = (int) ch;
            System.out.println("Character: '" + ch + "' ASCII Value: " + asciiValue);
        }
    }
}   