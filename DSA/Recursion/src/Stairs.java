import java.util.Scanner;

public class Stairs {
    private static int ways(int n){
        if(n <= 2) return n;
        return ways(n-1) + ways(n-2);
    }
    private static int ways1(int n){
        if(n <=2 ) return 1;
        if(n == 3) return 2;
        return ways1(n - 1) + ways1(n - 3);
    }
    private static int ways2(int n){
        if(n <= 2) return n;
        if(n == 3) return 4;
        return ways2(n-1) + ways2(n-2) + ways2(n-3);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of Stairs:");
        int n=sc.nextInt();
        System.out.println(ways2(n));
    }
}
