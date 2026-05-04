import java.util.Scanner;
import java.util.Stack;

import static java.lang.Character.isDigit;

public class PostFixEval {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Postfix expression:");
        String expr=sc.nextLine();
        int ans=eval(expr);
        System.out.println(ans);
    }
    public static int eval(String expr){
        Stack<Integer> operands=new Stack<>();
        Stack<Character> operators=new Stack<>();

        int i=0;

        while(i < expr.length()){
            char ch=expr.charAt(i);

            if(isDigit(ch)){
                int num=(ch - '0');
                operands.push(num);
            }else{
                performOper(operands,ch);
            }
            i++;
        }
        return operands.pop();
    }
    public static void performOper(Stack<Integer> operands,char ch){
        int y = operands.pop();
        int x = operands.pop();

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
