public class SortTwoEle {
    private static void sort(int[] arr){

        int first=-1;
        int second=-1;


        for(int i=0; i<arr.length-1; i++){
            if(arr[i] > arr[i+1]){
                if(first == -1) {
                    first = i;
                }
                    second=i+1;
            }
        }

        if(first != -1 && second != -1){
            swap(arr, first, second);
        }
    }

    private static void swap(int[] arr, int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    private static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 6, 7, 8, 10,9};
        sort(arr);
        print(arr);
    }
}
