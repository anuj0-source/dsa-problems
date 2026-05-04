import java.util.Scanner;

public class Power {
    private static int calc(int n,int x){
        if(n == 0 && x == 0) return -1;
        if(x == 0) return 1;
        int ans=calc(n,x/2);
        if(x % 2 == 0) return ans * ans;
        else return ans * ans * n;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int pow=sc.nextInt();
        System.out.println(calc(n,pow));
    }
}
