import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;

public class DecimalToBinary {
    private static void convert(int n, ArrayList<Integer> ans){
        if(n / 2 == 0){
            ans.add(0,n % 2);
            System.out.println(ans);
            return;
        }
        ans.add(0,n % 2);
        convert(n/2,ans);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> ans=new ArrayList<>();
        System.out.println("Enter a decimal :");
        int n=sc.nextInt();
        convert(n,ans);
    }
}
