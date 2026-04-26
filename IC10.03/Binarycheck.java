public class Binarycheck {
    public static void main(String[] args) {
        String str = "1010101";
        boolean isBinary = str.matches("[01]+");
        System.out.println("String: " + str);
        if (isBinary) {
            System.out.println(str + " is a binary number.");
        } else {
            System.out.println(str + " is not a binary number.");
        }
    }
}
