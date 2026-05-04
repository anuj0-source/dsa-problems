public class nextGreatestEle {
    public static void main(String[] args) {
        int[] arr={1,45,32,35,60,34,10,5,21};
        int[] great=findGreatest(arr);
        for (int ele:great){
            System.out.print(ele+" ");
        }
    }

    private static int[] findGreatest(int[] arr) {
        int[] newArr=new int[arr.length];

//        while(i<arr.length){
//            int great=0;
//            while (j<arr.length){
//                if(arr[j]>great){
//                    great=arr[j];
//                }
//                j++;
//            }
//
//            if(i==arr.length-1){
//                newArr[k]=-1;
//                return newArr;
//            }else {
//                newArr[k++] = great;
//            }
//            i++;
//            j=i+1;
//        }
//        return newArr;
        int max=-1;
        for(int i=arr.length-1; i>=0; i--){
         newArr[i]=max;
         if(arr[i]>max){
             max=arr[i];
         }

        }
        return newArr;
    }
}
