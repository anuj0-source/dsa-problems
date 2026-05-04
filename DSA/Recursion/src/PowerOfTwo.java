import java.util.Scanner;

public class PowerOfTwo {
    private static boolean power(double n){
        if(n <=0) return false;
        if(n == 1) return true;
        if(n % 2 != 0) return false;
        return power(n / 2);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        int n=sc.nextInt();
        boolean res=power(n);
        if(res) System.out.println(n+" is power of 2");
        else System.out.println(n +" not a power of 2");
    }
}
