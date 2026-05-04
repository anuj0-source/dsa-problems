import java.util.Scanner;

public class MinOperationToMakeNumZero{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        System.out.println(makeTheIntegerZero(num1,num2));

    }
        public static int makeTheIntegerZero(int num1, int num2) {

            for (int t = 1; t <= 36; t++) {
                long val = (long) num1 - (long) t * num2;

                if (val < 0)
                    return -1;

                if (Long.bitCount(val) <= t && t <= val) {
                    return t;
                }
            }

            return -1;
        }
}