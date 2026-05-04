import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        StringBuilder str=new StringBuilder(sc.nextLine());
        
        reverse(str);
        System.out.println(str);
    }
    private static void reverse(StringBuilder str){
        int i=0;
        int j=str.length()-1;
        while(i<j){
            char temp=str.charAt(i);
            str.setCharAt(i, str.charAt(j));
            str.setCharAt(j,temp);
            i++;
            j--;
        }
    }
}
