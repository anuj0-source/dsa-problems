import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Combinations {
    static List<List<Integer>> ans=new ArrayList<>();
    private static void print(int start,List<Integer> res,int k,int n){
        if(k == 0){
            List<Integer> li=new ArrayList<>(res);
            ans.add(li);
            return;
        }
        for(int i=start; i<=n; i++){
            res.add(i);
            print(i+1,res,k-1,n);
            res.remove(res.size() - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ans=new ArrayList<>();
        List<Integer> res=new ArrayList<>();
        System.out.println("Enter n:");
        int n=sc.nextInt();
        System.out.println("Enter k:");
        int k=sc.nextInt();
        print(1,res,k,n);
        System.out.println(ans);
    }
}
