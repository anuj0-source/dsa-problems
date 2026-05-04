import java.util.Scanner;

public class noOfTimesACharOccuring {

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter a String");

        String str=sc.nextLine();


        count(str);

    }

    private static void count(String str) {

//        int n=0;
//        int m=0;
//        char res = 0;
//        for(int i=0; i<str.length()-1; i++){
//            n=0;
//            for(int j=i+1; j<str.length(); j++){
//                if(str.charAt(i)==str.charAt(j)){
//                    n++;
//                }
//            }
//            if(n>m){
//                res=str.charAt(i);
//                m=n;
//            }
//
//        }
//        if(res==0){
//            System.out.println("Each characters are occuring only one time");
//        }else System.out.println(res);

        int[] freq=new int[26];

        for(int i=0; i<str.length(); i++){
            freq[(str.charAt(i)-97)]++;
        }

        int max= Integer.MIN_VALUE;
        int maxIndx=-1;

        for(int i=0; i<freq.length; i++){
            if(freq[i]>max){
                max=freq[i];
                maxIndx=i;
            }
        }
        System.out.println(((char) (maxIndx+97)) +" is occured :"+max+" times");
    }
}
