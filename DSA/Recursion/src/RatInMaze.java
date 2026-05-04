import java.util.Scanner;

public class RatInMaze {
    private static int maze(int sRow,int sCol,int eRow,int eCol){
        if(sRow == eRow || sCol == eCol) return 1;
        return maze(sRow,sCol+1,eRow,eCol) + maze(sRow+1,sCol,eRow,eCol);
    }
    private static int maze1(int m,int n){
        if(m == 0 || n == 0) return 1;
        return maze1(m,n - 1) + maze1(m - 1,n);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter ending row:");
        int m= sc.nextInt();
        System.out.println("Enter ending col:");
        int n=sc.nextInt();
//        System.out.println("No. of ways: "+maze(0,0,m,n));
        System.out.println("No. of ways: "+maze1(m,n));
    }
}
