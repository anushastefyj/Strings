public class Removechar {
    public static void main(String[] args) {
        String str = "Hello World from Java";
        char charToRemove = 'o';
        String result = str.replace(Character.toString(charToRemove), "");
        System.out.println("String after removing '" + charToRemove + "': " + result);
    }           
}
