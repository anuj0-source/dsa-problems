import java.util.Scanner;

public class SubSetSum {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the target:");

        int target=sc.nextInt();

        int[] arr={0,8,5,2,4};

        int[][] dp=new int[arr.length+1][target+1];

//        System.out.println(find(0, arr, dp, target) != 1);
        System.out.println(bottomUp(arr,target));
    }

    public static int find(int i,int[] arr ,int[][] dp, int target){
        // 1=false , 2=true
        if(target == 0) return dp[i][target]=2;
        if(i >= arr.length || target < 0) return 1;
        if(dp[i][target] != 0) return dp[i][target];

        int take=find(i+1,arr,dp,target-arr[i]);
        int notTake=find(i+1,arr,dp,target);

        if(take == 2 || notTake == 2) return dp[i][target]=2;
        else return dp[i][target]=1;

    }

    public static boolean bottomUp(int[] arr,int target){
        int n=arr.length;

        boolean[][] dp=new boolean[n+1][target+1];

        for(int i=0; i < dp.length; i++){
            dp[i][0]=true;
        }

        int p=dp.length;
        int q=dp[0].length;

        for (int i = p-2; i >=0 ; i--) {
            for (int j = q-1; j > 0; j--) {
                int ele=arr[i];

                dp[i][j]=(j - ele >= 0 && dp[i+1][j-ele]) || dp[i+1][j];

            }
        }

        return dp[0][target];
    }
}
