import java.util.Scanner;
import java.util.Stack;

import static java.lang.Character.isDigit;

public class InfixEval {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the expression: ");
        String s=sc.nextLine();
        int ans=eval(s);
        System.out.println(ans);
    }

    private static int eval(String s) {
        Stack<Integer> operands = new Stack<>();
        Stack<Character> operators = new Stack<>();
        int i = 0;
        while (i < s.length()) {
            char ch = s.charAt(i);

            if(ch == ' '){
                i++;
                continue;
            }
            if (isDigit(ch)) {
                int num = 0;
                while (i < s.length() && isDigit(s.charAt(i))) {
                    num = (num * 10) + (s.charAt(i) - '0');
                    i++;
                }
                i--;
                operands.push(num);
            } else {

                // jab tk phle wle operator ka precedence jyda hai ya fir equal hai
                while (!operators.isEmpty() && ch != '(' && ch != ')' && priority(ch) <= priority(operators.peek())) {
                    performOper(operands,operators);
                }
                if(ch == ')'){
                    while (operators.peek() != '(') performOper(operands,operators);
                    operators.pop();
                }else operators.push(ch);
            }
            i++;
        }
        while (!operators.isEmpty()) {
            performOper(operands,operators);
        }

        return operands.pop();
    }
    public static int priority(char c){
        return switch (c) {
            case '+', '-' -> 1;
            case '*', '/' -> 2;
            default -> 0;
        };
    }

    public static void performOper(Stack<Integer> operands,Stack<Character> operators){
        int y = operands.pop();
        int x = operands.pop();

        switch (operators.pop()){
            case '+' : operands.push(x + y);
                break;
            case '-' : operands.push(x - y);
                break;
            case '*' : operands.push(x * y);
                break;
            case '/' : operands.push(x / y);
                break;
        }
    }
}
