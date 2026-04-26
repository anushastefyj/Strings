public class BackTracking1 {

    public static void SingleSubset(int[] arr, int index, String current) {

        // Base condition
        if (index == arr.length) {
                System.out.print(curr);
                return;
            }
            FindSubStrings(str,index+1,curr+str.charAt(index));
            FindSubStrings(str,index+1,curr);
        }
        public static void main(String[] args) {
            String str="abc";
            FindSubStrings(str,0,"");
        }
    }=