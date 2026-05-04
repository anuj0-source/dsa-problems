import java.util.Scanner;

public class toggleChar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string:");
//        String str=sc.nextLine();
//        String res=toggle(str);
//        System.out.println(res);

        StringBuilder str=new StringBuilder(sc.nextLine());
        toggle(str);
        System.out.println(str);
    }

    private static void toggle(StringBuilder str) {
//        String res="";
//
//        for(int i=0; i<str.length(); i++){
//            String character= String.valueOf(str.charAt(i));
//            if(str.charAt(i)>=65 && str.charAt(i)<=90){
//
//                res+=character.toLowerCase();
//            }
//            else res+=character.toUpperCase();
//        }
//        return res;

        //using stringBuilder

        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)>=65 && str.charAt(i)<=90) str.setCharAt(i,(char)(str.charAt(i)+32));

            else str.setCharAt(i,(char) (str.charAt(i)-32));
        }

    }
}
