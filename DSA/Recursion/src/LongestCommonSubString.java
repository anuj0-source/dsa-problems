import java.util.*;

public class LongestCommonSubString {
    private static int count(String s1,String s2,int count,int i,int j){
        if(i == s1.length() || j == s2.length()){
            return count;
        }
        if(s1.charAt(i) == s2.charAt(j)) count=count(s1,s2,count+1,i+1,j+1);

        int c1=count(s1,s2,0,i+1,j);
        int c2=count(s1,s2,0,i,j+1);

        return Math.max(count,Math.max(c1,c2));
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1=sc.nextLine();
        System.out.println();
        System.out.print("Enter second string: ");
        String s2=sc.nextLine();
        System.out.println();
        System.out.println("Longest common substring length is: "+count(s1,s2,0,0,0));
    }
}
