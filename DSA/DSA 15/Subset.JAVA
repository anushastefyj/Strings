public class Subset {
    public static void sum(int[]arr,int target){
        int n=arr.length;
        int [][] dp=new int[n+1][target+1];
        dp[0][0]=1;
        for(int i=1;i<=target;i++){
            for (int s=0;s<=n;s++){
                dp[s][i]=dp[s-1][i];
                if(s>=arr[i-1]){
                    dp[s][i]+=dp[s-1][i-arr[i-1]];
                }
            }
        }
        System.out.println(dp[n][target]);
    
        }
        public static void main(String[] args){
            int arr[]={3,2,};
            int target=9;
            sum(arr,target);
        }
    