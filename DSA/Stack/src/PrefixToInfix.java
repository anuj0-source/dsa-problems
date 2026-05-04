import java.util.Scanner;
import java.util.Stack;

import static java.lang.Character.isDigit;
import static java.lang.Character.isLetter;

public class PrefixToInfix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter prefix expression:");
        String prefix=sc.nextLine();
        String infix=convert(prefix);
        System.out.println("Infix Expression: "+infix);
    }
    public static String convert(String prefix){
        Stack<String> oper=new Stack<>();

        int i=prefix.length() - 1;

        while (i >= 0){
            char ch=prefix.charAt(i);

            if(isDigit(ch) || isLetter(ch)){
                oper.push(ch + "");
            }else{
                performOper(oper,ch);
            }
            i--;
        }

        return oper.pop();
    }
    public static void performOper(Stack<String> oper,char operator){
        String x=oper.pop();
        String y=oper.pop();

        oper.push('(' + x + operator + y + ')');
    }
}
