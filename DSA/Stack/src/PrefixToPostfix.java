import java.util.Scanner;
import java.util.Stack;

import static java.lang.Character.isDigit;

public class PrefixToPostfix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter prefix Expression:");
        String prefix=sc.nextLine();
        String postfix=convert(prefix);
        System.out.println(postfix);
    }
    public static String convert(String prefix){
        Stack<String> op=new Stack<>();

        int i=prefix.length() - 1;

        while (i >= 0){
            char ch=prefix.charAt(i);

            if(isDigit(ch)){
                op.push(ch+"");
            }else{
                performOper(op,ch);
            }
            i--;
        }
        return op.pop();
    }
    public static void performOper(Stack<String> op,char operator){
        String x=op.pop();
        String y=op.pop();

        op.push(x + y + operator);
    }
}
