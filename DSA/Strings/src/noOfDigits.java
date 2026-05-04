import java.util.Scanner;

public class noOfDigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Integer n= sc.nextInt();

        System.out.println((n+"").length());
        char c='A';
        System.out.println(Character.isLetterOrDigit(c));
    }
}
