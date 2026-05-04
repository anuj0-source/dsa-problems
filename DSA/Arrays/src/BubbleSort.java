public class BubbleSort {
    public static void main(String[] args) {
        int[] arr={2,1,3,4,5};
        boolean res=check(arr);
        if(res){
            System.out.println("Sorted");
        }else {
            System.out.println("Unsorted");
        }

        sortDec(arr);
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        res =check(arr);
        if(res){
            System.out.println("Sorted");
        }else {
            System.out.println("Unsorted");
        }
    }
    public static boolean check(int[] arr){
        for(int i=0; i<arr.length-1; i++){
            if(arr[i] > arr[i+1]) return false;
        }
        return true;
    }

    public static void sort(int[] arr){
        int n=arr.length;
        boolean flag=true;
        for(int i=0; i<n-1; i++){
            for(int j=0; j<n-1-i; j++){
                if(arr[j] > arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    flag=false;
                }
            }
            if(flag) return;
        }
    }
    public static void sortDec(int[] arr){
        int n=arr.length-1;
        for(int i=0; i<n; i++){
            boolean flag=true;
            for(int j=0; j <n-i; j++){
                if(arr[j] < arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    flag=false;
                }
            }
            if (flag) return;
        }
    }
}
