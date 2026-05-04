public class SortZeroAndOne {
    public static void main(String[] args) {
        int[] arr={0,0,0,0,1,1,1,1};
        sort(arr);
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }

    static void sort(int[] arr) {
//        int zeros=0;
//        for(int ele:arr){
//            if(ele==0){
//                zeros++;
//            }
//        }
//        for(int i=0; i<zeros; i++){
//            arr[i]=0;
//        }
//        for(int j=zeros; j<arr.length; j++){
//            arr[j]=1;
//        }
        int i=0;
        int j=arr.length-1;
        while(i<j){
            if(arr[i]==0) i++;
            if(arr[j]==1) j--;
            else {
                arr[i]=0;
                arr[j]=1;
            }
        }
    }
}
