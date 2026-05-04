class Practice{
    private static void sort(int[] arr){
        int i=0;
        while(i < arr.length){
            while(arr[i] != i){
                swap(arr,i,arr[i]);
            }
            i++;
        }
    }

    private static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public static void main(String[] args) {
        int[] arr= {2,1,0,4,7,5,3,6};
        sort(arr);
        print(arr);
    }
    private static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}