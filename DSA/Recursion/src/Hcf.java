import java.util.Scanner;

public class Hcf {
    private static int find(int m,int n){
        int p= Math.min(m, n);
        int hcf=0;
        for(int i=1; i<=p; i++){
            if(m % i == 0 && n % i == 0) hcf=i;
        }

        return hcf;
    }

    private static int gcd(int a,int b){
        if(b % a == 0) return a;
        return gcd(b % a,a);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number : ");
        int m=sc.nextInt();
        System.out.println();
        System.out.print("Enter second number : ");
        int n=sc.nextInt();
        System.out.println();
        System.out.print("HCF of "+m+" and "+n+" : "+gcd(m,n));
    }
}
