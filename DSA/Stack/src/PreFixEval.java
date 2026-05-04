import java.util.Scanner;
import java.util.Stack;

import static java.lang.Character.isDigit;

public class PreFixEval {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter prefix expression:");
        String expr=sc.nextLine();
        int ans=eval(expr);
        System.out.println(ans);
    }
    public static int eval(String expr){
        Stack<Integer> operands=new Stack<>();

        int i=expr.length() - 1;

        while (i >= 0){
            char ch=expr.charAt(i);

            if(isDigit(ch)){
                operands.push(ch - '0');
            }else{
                performOper(operands,ch);
            }
            i--;
        }
        return operands.pop();
    }
    public static void performOper(Stack<Integer> operands,char ch){
        int x = operands.pop();
        int y = operands.pop();

        switch (ch){
            case '+' : operands.push(x + y);
                break;
            case '-' : operands.push(x - y);
                break;
            case '*' : operands.push(x * y);
                break;
            case '/' : operands.push((int) Math.floor((double) x / y));
                break;
            case '^' :operands.push((int) Math.pow(x,y));
                break;
        }
    }
}
