import java.util.Scanner;

public class BinaryStrings {
    private static void gen(String ans,int n){
        if(ans.length() == n){
            System.out.print(ans+" ");
            return;
        }

        if(ans.isEmpty() || ans.charAt(ans.length() - 1) == '0' ){
            gen(ans+"1",n);
            gen(ans+"0",n);
        }
        else gen(ans + "0",n);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        gen("",n);
    }
}
