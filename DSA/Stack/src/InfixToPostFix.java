import java.util.Scanner;
import java.util.Stack;

import static java.lang.Character.isDigit;
import static java.lang.Character.isLetter;

public class InfixToPostFix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your expression:");
        String expr=sc.nextLine();
        String postfix=convert(expr);
        System.out.println("Postfix Expression : "+postfix);
    }
    public static String convert(String expr){
        Stack<String> operands=new Stack<>();
        Stack<Character> operators=new Stack<>();

        int i=0;

        while(i < expr.length()){
            char ch=expr.charAt(i);

            if(ch == ' '){
                i++;
                continue;
            }

            if(isDigit(ch) || isLetter(ch)){
                int j=i;
                while (i < expr.length() && (isDigit(expr.charAt(i)) || isLetter(expr.charAt(i)))){
                    i++;
                }
                operands.push(expr.substring(j,i));
                i--;
            }else{
                while(!operators.isEmpty() && isValid(ch) && priority(ch) <= priority(operators.peek())){
                    performOper(operands,operators);
                }

                if(ch == ')'){
                    while (!operators.isEmpty() && operators.peek() != '('){
                        performOper(operands,operators);
                    }
                    operators.pop();
                }

                else operators.push(ch);
            }
            i++;
        }
        while (!operators.isEmpty()) performOper(operands,operators);

        return operands.pop();
    }
    public static boolean isValid(char ch){
        if(ch == '(' || ch == ')' || ch == '^') return false;
        else return true;
    }
    public static int priority(char c){
        return switch (c) {
            case '+', '-' -> 1;
            case '*', '/' -> 2;
            case '^' -> 3;
            default -> 0;
        };
    }
    public static void performOper(Stack<String> operands ,Stack<Character> operators){
        String y=operands.pop();
        String x=operands.pop();
        char op=operators.pop();

        operands.push(x + y + op);
    }
}
