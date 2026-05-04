import java.util.Scanner;

public class evenPositionReplace {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string:");
        String str=sc.nextLine();
        String res=replace(str);
        System.out.println(res);
    }
    public static String replace(String str){

        String res="";
        for(int i=0; i<str.length(); i++){
            if(i%2==0){
                res+="a";
            }
            else res+=str.charAt(i);
        }
        return res;
    }
}
