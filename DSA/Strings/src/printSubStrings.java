import java.util.Scanner;

public class printSubStrings {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string:");
        String str=sc.nextLine();

        String subStr=print(str);

        System.out.println(subStr);
    }
    public static String print(String str){
        String res="";
        for(int i=0; i<str.length(); i++){
            for (int j=i+1; j<=str.length(); j++){
                res+=str.substring(i,j)+" ";
            }
        }
        return res;


    }
}
