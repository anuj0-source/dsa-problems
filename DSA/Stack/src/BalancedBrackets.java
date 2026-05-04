import java.util.Scanner;
import java.util.Stack;

public class BalancedBrackets {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter String: ");
        String s=sc.nextLine();
        System.out.println();
        System.out.println(isBalanced(s));
    }
    public static boolean isBalanced(String s){
        if(s.length() <= 1) return false;
        Stack<Character> st=new Stack<>();
        int i=0;
        while(i < s.length()){
            if(s.charAt(i) == ')'){
                if(st.peek() == '(') st.pop();
                else return false;
            }
            else st.push(s.charAt(i));
            i++;
        }
        return st.isEmpty();
    }
}
