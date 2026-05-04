import java.util.Scanner;

public class ReverseNum {
    private static void rev(int n,int res){
        if(n / 10 ==0){
            res=res *10 + (n % 10);
            System.out.println(res);
            return;
        }
        res=res * 10 + (n % 10);
        n/=10;
        rev(n,res);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        int n=sc.nextInt();
        rev(n,0);
    }
}

