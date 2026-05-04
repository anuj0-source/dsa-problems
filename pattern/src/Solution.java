import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println();

        int[] a={1,2,3,4,5};
        int[] b={6,7,8,9,10};

        int[] ans=merge(a,b);
        for (int i = 0; i < ans.length; i++) {
            System.out.printf(ans[i]+" ");
        }


    }
    public static int[] merge(int[] a,int[] b){
        int[] merged=new int[a.length + b.length];

        int i=0;
        int j=0;
        int k=0;

        while (i < a.length && j < b.length){
            if(a[i] < b[j]){
                merged[k++]=a[i++];
            }
            else merged[k++]=b[j++];
        }

        while (i < a.length){
            merged[k++]=a[i++];
        }

        while (j < b.length){
            merged[k++]=b[j++];
        }

        return merged;
    }
}