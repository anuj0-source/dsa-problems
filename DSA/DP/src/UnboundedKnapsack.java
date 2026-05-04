import java.util.Arrays;

public class UnboundedKnapsack {

    public static void main(String[] args) {
        int[] price={5,3,7,16};
        int[] weight={1,2,8,10};
        int capacity=8;
        int[][] dp=new int[price.length+1][capacity+1];

        for(int[] arr:dp){
            Arrays.fill(arr,-1);
        }

        System.out.println("max. Profit:"+profit(0,price,weight,capacity,dp));

    }
    public static int profit(int i,int[] price,int[] weight,int capacity,int[][] dp){

        if(i >= price.length || capacity <= 0) return 0;
        if(dp[i][capacity] != -1) return dp[i][capacity];
        int pick=0;
        if(capacity - weight[i] >=0) pick=price[i]+profit(i,price,weight,capacity - weight[i],dp);
        int skip=profit(i+1,price,weight,capacity,dp);

        return dp[i][capacity]=Math.max(pick,skip);
    }
}
