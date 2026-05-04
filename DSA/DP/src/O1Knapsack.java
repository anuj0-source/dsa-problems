import java.util.Arrays;
import java.util.Scanner;

class O1Knapsack{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter capacity of Knapsack:");
        int capacity=sc.nextInt();
        int[] price={15,14,10,45,30};
        int[] weight={2,5,1,3,4};
        int[][] dp=new int[price.length + 1][capacity + 1];
        for(int[] arr : dp){
            Arrays.fill(arr,-1);
        }
//        int profit=knapsack(0,price,weight,capacity,dp);
        System.out.println(bottomUp(price,weight,capacity));
//        System.out.println("Max. Profit:"+profit);
    }
    public static int knapsack(int i,int[] price,int[] weight,int cap,int[][] dp){

        if(i >= price.length) return 0;
        if(cap == 0) return dp[i][cap]=0;

        if(dp[i][cap] != -1) return dp[i][cap];
        int take=0;

        if (cap - weight[i] >= 0) take=price[i]+knapsack(i + 1,price,weight,cap-weight[i],dp);
        int notTake=knapsack(i+1,price,weight,cap,dp);

        return dp[i][cap]=Math.max(take,notTake);

    }

    public static int bottomUp(int[] price,int[] weight,int capacity){
        int[] prev=new int[capacity + 1];
        int m=price.length;
        int n=capacity + 1;

        for(int i=m-1; i >= 0; i--){
            int[] curr=new int[n];
            for(int j=1; j < n; j++){
                if(j < weight[i]) curr[j]=prev[j];

                else curr[j]=Math.max(price[i] + prev[j - weight[i]],prev[j]);

            }
            prev=curr;
        }

        return prev[capacity];
    }
}