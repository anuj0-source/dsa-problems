import java.util.Arrays;
import java.util.Scanner;

public class ShortestCommonSubsequence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter first string:");
        String s1=sc.nextLine();

        System.out.println("Enter second string:");
        String s2=sc.nextLine();

        lengthOfSs(s1,s2);

//        System.out.println("Shortest Length of shortest supersequence: "+lengthOfSs(s1,s2));
    }

    public static void lengthOfSs(String s1,String s2){

        int[][] dp=new int[s1.length()+1][s2.length()+1];

        String lc=lcs(s1,s2,dp);

        System.out.println("Longest common subsequence: "+lc);

        int i=0;
        int j=0;
        int k=0;
        StringBuilder ss=new StringBuilder();
        while(i < s1.length() && j < s2.length() && k < lc.length()){
            if(s1.charAt(i) == lc.charAt(k) && s2.charAt(j) == lc.charAt(k)){
                ss.append(lc.charAt(k++));
                i++;
                j++;
            }
            else if(s1.charAt(i) == lc.charAt(k) || s2.charAt(j) == lc.charAt(k)){
                if(s1.charAt(i) == lc.charAt(k)){

                    while(s2.charAt(j) != lc.charAt(k)) ss.append(s2.charAt(j++));

                }
                else{
                    while(s1.charAt(i) != lc.charAt(k)) ss.append(s1.charAt(i++));
                }

                ss.append(lc.charAt(k++));
                i++;
                j++;


            }
            else {
                ss.append(s1.charAt(i++));
                ss.append(s2.charAt(j++));
            }
        }

        while (i < s1.length()) ss.append(s1.charAt(i++));
        while (j < s2.length()) ss.append(s2.charAt(j++));

        System.out.println("Shortest supersequence: "+ss);

    }
    public static String lcs(String s1,String s2,int[][] dp){

        int m=dp.length;
        int n=dp[0].length;

        for (int i = m-2; i >= 0 ; i--) {
            for(int j=n - 2; j >= 0; j--){
                if(s1.charAt(i) == s2.charAt(j)) dp[i][j]=1 + dp[i+1][j+1];

                else dp[i][j]=Math.max(dp[i][j+1],dp[i+1][j]);

            }
        }

        for(int[] row : dp){
            for (int ele: row){
                System.out.print(ele+" ");
            }
            System.out.println();
        }

        StringBuilder ans=new StringBuilder();

        int i=0;
        int j=0;

        while(i < (m - 1) && j < (n - 1)){

            if(s1.charAt(i) == s2.charAt(j)) {
                ans.append(s1.charAt(i));
                i++;
                j++;
            }

            else if(dp[i][j+1] >= dp[i+1][j]) j++;

            else i++;

        }
        return ans.toString();
    }
}
