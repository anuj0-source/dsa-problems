public class LowerBound {
    static void find(int[] arr,int x){
        int low=0;
        int high=arr.length-1;



        int lb=arr.length;
        while (low <=high){
            int mid= low + (high -low)/2;
            if(arr[mid] >= x){
                lb=Math.min(lb,mid);
                high=mid-1;
            }
            else if (arr[mid] < x) low=mid+1;
        }
        System.out.println(lb);
    }

    public static void main(String[] args) {
        int[] arr={20,30,35,40,50};
        find(arr,60);
    }

}
