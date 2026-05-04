import java.util.LinkedHashMap;

class MergeSort{
    private static void merge(int[] a,int[] b,int[] merged){
        int i=0, j=0, k=0;
        while(i < a.length && j < b.length){
            if(a[i] <= b[j]) merged[k++] = a[i++];
            else merged[k++] = b[j++];
        }
        while(i < a.length) merged[k++]=a[i++];
        while (j < b.length) merged[k++]=b[j++];
    }
    private static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    private static void sort(int[] arr){

        if(arr.length == 1){
            return;
        }
        int[] left=new int[arr.length / 2];
        int[] right;

        if(arr.length % 2 != 0){
            right=new int[arr.length / 2 + 1];
        }else{
            right=new int[arr.length / 2];
        }

        helper(arr,left,0);
        helper(arr,right,left.length);

        sort(left);
        sort(right);

        mergeDescending(left,right,arr);
    }
    private static int sortWithInversion(int[] arr){

        if(arr.length == 1){
            return 0;
        }
        int[] left=new int[arr.length / 2];
        int[] right;

        if(arr.length % 2 != 0){
            right=new int[arr.length / 2 + 1];
        }else{
            right=new int[arr.length / 2];
        }

        helper(arr,left,0);
        helper(arr,right,left.length);

        int c1=sortWithInversion(left);
        int c2=sortWithInversion(right);
        int countInv=countInversion(left,right) + c1 +c2;
        merge(left,right,arr);
        return countInv;
    }

    private static int countInversion(int[] a,int[] b){
        int count=0;
        int i=0;
        int j=0;
        while (i < a.length && j < b.length){
            if(a[i] > b[j]){
                count+= a.length - i;
                j++;
            }
            else i++;
        }

        return count;
    }

    private static void helper(int[] origin,int[] copy,int indx){
        int j=0;
        while(j < copy.length){
            copy[j++]=origin[indx++];
        }
    }

    private static void mergeDescending(int[] a,int[] b,int[] merged){
        int i=0, j=0, k=0;
        while(i < a.length && j < b.length){
            if(a[i] > b[j]) merged[k++]=a[i++];
            else merged[k++] = b[j++];
        }

        while (i < a.length){
            merged[k++]=a[i++];
        }

        while(j < b.length) merged[k++]=b[j++];

    }

    public static void main(String[] args) {

        int[] a={109,33,89,27,60,10,70};
//        int[] a={1,2,55,67,95};
        int[] b={2,5,6,7,9,11};
//        int[] c=merge(a,b);
//        System.out.println("No. of inversions : "+sortWithInversion(a));
        sort(a);
        print(a);
    }
}