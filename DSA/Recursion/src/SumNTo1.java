import java.util.Scanner;

public class SumNTo1 {
    private static int sum(int n){
        if(n <= 0) return 0;
        if(n==1) return 1;

        return n + sum(n-1);
    }
    private static void print(int n){
        System.out.print(n+" ");
        if(n == 1) return;
        print(n-1);
    }

    private static void print1(int n){
        if(n == 0) return;
        print1(n-1);
        System.out.print(n+" ");
    }
    private static void print2(int n,int from){
        System.out.println(from);
        if(from == n) return;
        print2(n,from+1);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
//        System.out.println(sum(n));
        print2(n,1);
    }
}
