public class FindingNum
{
    public static boolean isPresent(int[]arr, int target){
        for(int num:arr){
            if(num ==target){
                
                return true;
            }
        }
            return false;
        }
        public static void main(String args[]){
            int arr[]={10,45,8,9,67,9};
            int target=10;
            System.out.println(isPresent(arr, target));

        }

    }