import java.util.Scanner;

public class LongestCommonSubsequence {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter String 1:");
        String s1=sc.nextLine();

        System.out.println("Enter String 2:");
        String s2=sc.nextLine();

        int m=s1.length();
        int n=s2.length();

        int[][] dp=new int[m+1][n+1];

        for (int i = m-1; i >= 0 ; i--) {
            for(int j=n-1; j >= 0; j--){

                if(s1.charAt(i) == s2.charAt(j)) dp[i][j]=1 + dp[i+1][j+1];

                else{
                    int a=dp[i][j+1];
                    int b=dp[i+1][j];

                    dp[i][j]=Math.max(a,b);

                }
            }
        }

        StringBuilder ans= new StringBuilder();
        int i=0;
        int j=0;

        while(i < m && j < n){

            int right=dp[i][j+1];
            int dia=dp[i+1][j+1];
            int down=dp[i+1][j];

            if(s1.charAt(i) == s2.charAt(j)) {
                ans.append(s1.charAt(i));
                i++;
                j++;
            }

            else if(right >= down) j++;

            else i++;

        }

        System.out.println("Longest Common Subsequence: "+ans);

    }
}
