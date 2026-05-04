import java.util.Scanner;

public class highestNo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of array");
        int n=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter strings :");
        String[] str=new String[n];

        for (int i=0; i< str.length; i++){
            str[i]=sc.nextLine();
        }

        String res=largest(str);
        System.out.println(res);

    }
    private static String largest(String [] str) {
        if(str.length==1) return str[0];
        String maxStr="";
        for(int i=0; i<str.length-1; i++){
            String s1=purify(str[i]);
            System.out.println(s1);
            if(s1.length()>maxStr.length()) maxStr=s1;
            if(s1.length() == maxStr.length()){
                for(int j=0; j<s1.length(); j++){
                    if(s1.charAt(j) > maxStr.charAt(j)) maxStr=s1;

                }
            }
        }
        return maxStr;

    }

    private static String purify(String s1) {
        String res="";
        for (int i=0; i<s1.length(); i++){

            if(s1.charAt(i) !='0'){
                res=s1.substring(i);
                return res;
            } else if (i == s1.length() - 1) {
                return s1;
            }
        }
        return s1;
    }
}
