public class ValidParenthesis {
    private static void printParen(String ans,int opening,int closing,int n){
        if(opening + closing == 2*n){
            System.out.print(ans+" ");
            return;
        }
        if( opening < n){
            printParen(ans + "(",opening+1,closing,n);
        }
        if(closing < opening && closing <n){
            printParen(ans + ")",opening,closing+1,n);
        }
    }

    public static void main(String[] args) {
        int n=100;
        printParen("",0,0,n);
    }
}
