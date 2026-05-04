import java.util.Scanner;

public class countVowels {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any word");
        String str=sc.nextLine();
        String vowels="AEIOUaeiou";
        int noOfVow=0;
        for(int i=0; i<str.length(); i++){
            for(int j=0; j<vowels.length(); j++){
                if(str.charAt(i)==vowels.charAt(j)) noOfVow++;
            }
        }

        System.out.println("No of Vowels: "+noOfVow);

    }
}
