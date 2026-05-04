class Solution {
    static int ans;

    public static int findKthLargest(int[] nums, int k) {
        ans = -1;
        int indx = (nums.length - k) + 1; // 1-based index for kth smallest
        quickSelect(nums, 0, nums.length - 1, indx);
        return ans;
    }

    public static int findKthSmallest(int[] nums,int k){
        ans=-1;
        quickSelect(nums,0, nums.length -1,k);
        return ans;
    }


    public static void quickSelect(int[] arr, int low, int high, int indx) {
        if (low > high) return;

        int pivotIndx = partition(arr, low, high);

        // check pivot position (remember indx is 1-based)
        if (pivotIndx + 1 == indx) {
            ans = arr[pivotIndx];
            return;
        }

        if (indx < pivotIndx + 1) {
            quickSelect(arr, low, pivotIndx - 1, indx);
        } else {
            quickSelect(arr, pivotIndx + 1, high, indx);
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pIndx = low;          // pivot index = low
        int pVal = arr[pIndx];    // pivot value

        // find correct position of pivot
        int corrPivIndx = low;
        for (int i = low + 1; i <= high; i++) {
            if (arr[i] < pVal) corrPivIndx++;
        }

        // move pivot to its correct position
        swap(arr, pIndx, corrPivIndx);

        // rearrange elements around pivot
        int i = low, j = high;
        while (i < corrPivIndx && j > corrPivIndx) {
            while (i < corrPivIndx && arr[i] < pVal) i++;
            while (j > corrPivIndx && arr[j] >= pVal) j--; // fix: >= not >
            if (i < corrPivIndx && j > corrPivIndx) swap(arr, i, j);
        }

        return corrPivIndx;
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr={2,3,1,10,9,4,8,5};
        System.out.println(findKthLargest(arr,5));
        System.out.println(findKthSmallest(arr,5));
    }
}
