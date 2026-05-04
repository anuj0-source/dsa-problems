import java.util.Scanner;

public class SumOfOddNo {
    private static int sum(int a,int b){
        if(b == a){
            if(a % 2 !=0) return a;
            else return 0;
        }
        if(b % 2 != 0){
            return b+sum(a,b-1);
        }
        else return sum(a, b - 1);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a :");
        int a=sc.nextInt();
        System.out.println("Enter b :");
        int b=sc.nextInt();
        System.out.println(sum(a,b));
    }
}
