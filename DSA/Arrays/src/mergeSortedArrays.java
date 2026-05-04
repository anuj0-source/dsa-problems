public class mergeSortedArrays {
    public static void main(String[] args) {
        int[] arr1={3,4,7,10,15};
        int[] arr2={1,2,6,9,12,20};
        int[] merged=merge(arr1,arr2);
        for(int ele:merged){
            System.out.print(ele+" ");
        }
    }

    private static int[] merge(int[] arr1, int[] arr2) {
        int[] newArr=new int[arr1.length+arr2.length];
        int i=0,j=0,k=0;

        while (i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
                newArr[k]=arr1[i];
                k++;
                i++;
            }else {
                newArr[k]=arr2[j];
                j++;
                k++;
            }

        }

        while(i<arr1.length){
            newArr[k]=arr1[i];
            i++;
            k++;
        }
        while (j<arr2.length){
            newArr[k]=arr2[j];
            k++;
            j++;
        }
        return newArr;
    }
}
