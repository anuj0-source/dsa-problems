public class SelectionSort {
    public static void main(String[] args) {
        int[] arr={54,11,28,47,91,63};
        sol(arr);

        for(int ele:arr){
            System.out.print(Math.abs(ele)+" ");
        }

    }

    static void sort(int[] arr){
        int n= arr.length-1;
        for(int i=0; i<n; i++){
            int minEle=Integer.MAX_VALUE;
            int minIndx=i;
            for(int j=i; j<=n; j++){
                if(arr[j] < minEle) {
                    minEle=arr[j];
                    minIndx=j;
                }
            }
            int temp =arr[i];
            arr[i]=arr[minIndx];
            arr[minIndx]=temp;

        }
    }
    static void sort2(int[] arr){
        int n= arr.length -1;

        for(int i=n; i>0; i--){
            int maxEle=Integer.MIN_VALUE;
            int maxIndx=i;
            for(int j=i; j>=0; j--){
                if(arr[j] > maxEle) {
                    maxEle=arr[j];
                    maxIndx=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[maxIndx];
            arr[maxIndx]=temp;
        }
    }
    static void sol(int[] arr){
        for(int i=0; i<arr.length; i++){
            int minEle=Integer.MAX_VALUE;
            int minIndx=i;
            for (int j=0; j<arr.length; j++){
                if(arr[j] < minEle && arr[j] > 0){
                    minEle=arr[j];
                    minIndx=j;
                }
            }

            arr[minIndx]=-i;

        }
    }
}
