import java.util.Scanner;

public class Encryption {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String s= sc.nextLine();
        System.out.println("Enter down number: ");
        int down=sc.nextInt();
        String encrypted= cipher(s,down);
        System.out.println("Encrypted word : "+ encrypted);
    }

    static String cipher(String s, int down){
        StringBuilder ans=new StringBuilder("");

        for(int i=0; i < s.length(); i++){

            char ch=s.charAt(i);
            if(ch == ' ') ans.append(ch);

            else{
                int newChar = 0;

                if (ch >= 'a' && ch <= 'z') newChar = 'a' + ((ch - 'a' + down) % 26);
                else if (ch >= 'A' && ch <= 'Z') newChar ='A' + ((ch - 'A' + down) % 26);

                ans.append((char) newChar);
            }
        }

        return ans.toString();
    }
}
