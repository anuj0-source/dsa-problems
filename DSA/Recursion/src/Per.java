import java.util.Scanner;

public class Per {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter n: ");
        int n=sc.nextInt();
        System.out.println("Enter k: ");
        int k=sc.nextInt();

        find(n,k,1,"");

    }

    public static void find(int n,int k,int i,String ans){
        if(k == ans.length()){
            System.out.println(ans);
            return;
        }
        if(i > n) return;

        find(n,k,i+1,ans+i);
        find(n,k,i+1,ans);

    }
}
