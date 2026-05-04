import java.util.Scanner;

public class PrintArrEle {
    private static void printArr(int[] arr,int n){
        if(n == -1) return;
        printArr(arr,n - 1);
        System.out.print(arr[n] + " ");
    }

    private static void printStr(String s,int n){
        if(n == -1) return;
        printStr(s,n - 1);
        System.out.print(s.charAt(n));
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int[] arr={1,2,4,5,65,67,5,3};
        printArr(arr,arr.length-1);
        System.out.println();

        System.out.println("Enter a String :");
        String s=sc.nextLine();
        printStr(s,s.length()-1);
    }
}
