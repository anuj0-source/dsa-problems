import java.util.HashSet;

class QuickSort{
    private static int partition(int[] arr,int low,int high){
        int pIndx;

        // take first element as pivot;
//        pIndx=low;

        //take random pivot element
        pIndx = low + (int)(Math.random() * (high - low + 1));

        int pivotValue=arr[pIndx];

        // place pivot at its correct index
        int correctPivotPosition= low;
        for(int i=low; i<=high; i++){
            if(i == pIndx) continue;
            if(arr[i] < pivotValue) correctPivotPosition++;
        }
        swap(arr,pIndx,correctPivotPosition);

        // now partition
        int i=low, j=high;

        while(i < correctPivotPosition && j > correctPivotPosition){
            while(i < correctPivotPosition && arr[i] < arr[correctPivotPosition]){
                i++;
            }
            while(j> correctPivotPosition && arr[j] > arr[correctPivotPosition]){
                j--;
            }
            if(i < correctPivotPosition && j > correctPivotPosition) swap(arr,i,j);
        }

        return correctPivotPosition;
    }

    private static void sort(int[] arr,int low,int high){

        // base case
        if(low >= high){
            return;
        }

        // partition
        int pivotIndx=partition(arr,low,high);

        // sort left part
        sort(arr,low,pivotIndx-1);

        // sort right part
        sort(arr,pivotIndx + 1, high);

    }

    private static void swap(int[] arr,int i,int j){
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
        int[] arr={4,6,3,2,1,5};
        sort(arr,0, arr.length-1);
        print(arr);
    }

}