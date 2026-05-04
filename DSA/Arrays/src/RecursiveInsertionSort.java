public class RecursiveInsertionSort {
    public static void main(String[] args) {
        int[] arr={10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        sort(arr,1);

        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }

    static void sort(int[] arr,int n){
        if(n == arr.length) return;

        int i=n;

        while(i >= 1 && arr[i] < arr[i - 1]){
            swap(arr,i,i-1);
            i--;
        }

        sort(arr,n+1);
    }

    static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}
