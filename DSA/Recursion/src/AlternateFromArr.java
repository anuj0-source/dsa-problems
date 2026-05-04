import java.util.*;

public class AlternateFromArr {

    static void generate(int[] A,int[] B){
        for(int a : A){
            ArrayList<Integer> curr=new ArrayList<>();
            curr.add(a);
            generateUtil(A,B,curr,a,false);
        }
    }

    private static void generateUtil(int[] A, int[] B, ArrayList<Integer> curr, int a, boolean isA) {
        if(isA){
            for(int ele : A){
                if(a < ele){
                    curr.add(ele);
                    generateUtil(A,B,curr,ele,false);
                    curr.remove(curr.size() - 1);
                }
            }
        }else{
            for(int ele : B){
                if(a < ele){
                    curr.add(ele);
                    System.out.println(curr);
                    generateUtil(A,B,curr,ele,true);
                    curr.remove(curr.size() - 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] A = {10, 15, 25};
        int[] B = {1, 5, 20, 30};

        generate(A, B);

    }
}
