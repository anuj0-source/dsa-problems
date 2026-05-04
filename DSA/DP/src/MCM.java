import java.util.Arrays;

public class MCM {
    public static void main(String[] args) {

        int[][] mat={{2,3,1},{3,1,3}};

        int[][] dp=new int[mat[0].length][mat[0].length];

//        for(int[] row : dp){
//            Arrays.fill(row,-1);
//        }
//
//        System.out.println(solve(0,mat[0].length-1,mat,dp));

        for(int len=1; len < dp.length; len++){
            for(int i=0; i < dp.length - len; i++){
                int j=i + len;
                    dp[i][j]=Integer.MAX_VALUE;
                    for(int k=i; k < j; k++){
                        int cost=dp[i][k] + dp[k+1][j] + mat[0][i] * mat[1][k] * mat[1][j];
                        dp[i][j]=Math.min(cost,dp[i][j]);
                    }
            }
        }
        for(int[] row : dp){
            for (int ele : row){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        System.out.println("Min cost : "+dp[0][mat[0].length-1]);
    }

    static int solve(int i,int j,int[][] mat,int[][] dp){
        if(i == j || i > j) return 0;

        if(dp[i][j] != -1) return dp[i][j];

        int minCost=Integer.MAX_VALUE;

        for(int k=i; k < j; k++){
            int cost=solve(i,k,mat,dp) + solve(k+1,j,mat,dp);

            int[] x={mat[0][i],mat[1][k]};
            int[] y={mat[0][k+1],mat[1][j]};

            cost+=x[0] * y[0] *y[1];

            minCost=Math.min(cost,minCost);
        }

        return dp[i][j]=minCost;

    }
}