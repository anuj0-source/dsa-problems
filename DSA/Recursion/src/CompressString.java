import java.util.Scanner;

public class CompressString {
    private static String compress(String s,String ans,int n,int count,char prev,char curr){
        if(curr != prev || s.length() == n){
            String st=count + "" + prev ;
            count=0;
            return st;
        }
        return compress(s,ans,n+1,count+1, curr,curr=s.charAt(n));
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();

        System.out.println(compress(s,"",0,-1,s.charAt(0),s.charAt(0)));
    }
}
