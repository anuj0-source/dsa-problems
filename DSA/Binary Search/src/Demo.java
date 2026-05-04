class Demo{
    public static void main(String[] args) {
        int[] arr={1,2,8,12,15,20};
        int key=12;
        int res=search(arr,key,0,arr.length-1);
        if(res==-1){
            System.out.println("Not found!");
        }else{
            System.out.println("Found at: "+res);
        }
    }
    static int search(int[] arr,int key,int low,int high){
        while(low <= high){
            int mid=(low+high) /2;
            if(arr[mid] == key) return mid;
            else if(arr[mid] > key) high=mid-1;
            else low=mid+1;
        }
        return -1;
    }
}