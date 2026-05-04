import java.util.Scanner;
import java.util.Stack;

import static java.lang.Character.isDigit;
import static java.lang.Character.isLetter;

public class PostfixToPrefix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter postfix expression:");
        String postfix=sc.nextLine();
        String prefix=convert(postfix);
        System.out.println(prefix);
    }
    public static String convert(String postfix){
        Stack<String> oper=new Stack<>();

        int i=0;

        while (i < postfix.length()){
            char ch=postfix.charAt(i);
            if(ch == ' '){
                i++;
                continue;
            }
            if(isDigit(ch) || isLetter(ch)){
                oper.push(ch+"");
            }else{
                performOper(oper,ch);
            }

            i++;
        }

        return oper.pop();
    }
    public static void performOper(Stack<String> oper,char op){
        String y=oper.pop();
        String x=oper.pop();

        oper.push(op + x + y);
    }
}
