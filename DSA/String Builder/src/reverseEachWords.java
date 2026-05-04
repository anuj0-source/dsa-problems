import java.util.Scanner;

public class reverseEachWords {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        StringBuilder str=new StringBuilder(sc.nextLine());
        StringBuilder res=new StringBuilder(reverseWords(str));
        System.out.println(res);
    }
    private static StringBuilder reverseWords(StringBuilder str){
        int i=0 , j=1;
        StringBuilder res = new StringBuilder();
        while(j<str.length()){
            if(str.charAt(j)==' '){
                res.append(reverse(new StringBuilder(str.substring(i,j)))+" ");
                i=j+1;
                j++;
            } else if (j==str.length()-1) {
                res.append(reverse(new StringBuilder(str.substring(i,j+1)))+" ");
                i=j;
                j++;
            } else j++;
        }
        return res;
    }

    private static StringBuilder reverse(StringBuilder str){

        int i=0;
        int j=str.length()-1;
//        StringBuilder sb=new StringBuilder();
        while (i<j){
            char temp=str.charAt(i);
            str.setCharAt(i,str.charAt(j));
            str.setCharAt(j,temp);
            i++;
            j--;
        }
        return str;
    }
}
