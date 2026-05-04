import java.util.Scanner;

public class Permutations {
    private static void per(String s,String ans){
        if(s.isEmpty()){
            System.out.print(ans+" ");
            return;
        }
        for(int i=0; i<s.length(); i++){
            per(s.substring(0,i) + s.substring(i+1),ans+s.charAt(i));
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string :");
        String s=sc.nextLine();
        per(s,"");
    }

}
