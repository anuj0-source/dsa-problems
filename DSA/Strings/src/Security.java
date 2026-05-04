import java.util.Scanner;

public class Security {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String s= sc.nextLine();
        String encrypted=encrypt(s);
        System.out.println("Encrypted word : "+ encrypted);
    }

    static String encrypt(String s){
        StringBuilder ans=new StringBuilder("");

        for(int i=0; i < s.length(); i++){
            char ch=s.charAt(i);

            if(ch == ' ') ans.append(ch);

            else{
                char newChar = (char) (ch + 3);

                if (newChar > 122) newChar = (char) (96 + (newChar % 122));
                if (newChar > 90 && newChar < 97) newChar = (char) (64 + (newChar % 90));

                ans.append(newChar);
            }
        }

        return ans.toString();
    }
}
