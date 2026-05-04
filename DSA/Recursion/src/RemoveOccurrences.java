import java.util.Scanner;

public class RemoveOccurrences {
    private static String remove(String s,int n){
        if(n == -1) return "";
        String ans=remove(s,n-1);

        if(s.charAt(n) != 'a') return ans + s.charAt(n);
        else return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String s=sc.nextLine();

        String ans=remove(s,s.length()-1);
        System.out.println(ans);
    }
}
