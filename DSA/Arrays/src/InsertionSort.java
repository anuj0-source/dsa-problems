public class InsertionSort {
    static void sort(int[] arr){
        for(int i=0; i<arr.length-1; i++){
            int j=i+1;
            while(j>0 && arr[j] < arr[j-1]){
                int temp=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;
                j--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr={10,-4,20,1,8,-6};
        sort(arr);

        for(int ele: arr){
            System.out.print(ele+" ");
        }
    }
}
