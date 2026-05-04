import java.util.Arrays;
import java.util.Scanner;

public class LongestCommonSubstring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter first String:");
        String s1=sc.nextLine();

        System.out.println("Enter second String:");
        String s2=sc.nextLine();

        int[][] dp=new int[s1.length()+1][s2.length()+1];

        int len=0;

        for(int i=s1.length() - 1; i >= 0; i--){
            for(int j=s2.length() - 1; j >= 0; j--){
                if(s1.charAt(i) == s2.charAt(j)) dp[i][j]=1 + dp[i+1][j+1];

                else dp[i][j]=0;

                len=Math.max(dp[i][j],len);

            }
        }


        System.out.println("Length of Longest Common Substring: "+len);

        int i=0;
        int j=0;

        boolean flag=false;
        for(i=0; true; i++){
            for (j=0; j <= s1.length(); j++){
                if(dp[i][j] == len){
                    flag=true;
                    break;
                }

            }
            if (flag) break;

        }

        StringBuilder substring=new StringBuilder();

        while(i < s1.length() && j < s2.length()){
            substring.append(s1.charAt(i));
            i++;
            j++;
        }

        System.out.println("Longest Common Substring: " +substring);

    }
}
