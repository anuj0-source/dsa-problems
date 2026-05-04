import java.util.Scanner;

public class SubSet {
    private static void print(String s,int n,String ans){
        if(n == s.length()){
            System.out.print(ans+" ");
            return;
        }
        print(s,n+1,ans+s.charAt(n)); // take
        print(s,n+1,ans); // don't take
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String:");
        String s=sc.nextLine();
        print(s,0,"");
    }
}
