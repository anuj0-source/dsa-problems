import java.util.Arrays;

public class PrintArr {
    private static void print(int[] arr){
        if(arr.length == 1){
            System.out.println(Arrays.toString(arr));
            return;
        }
        System.out.println(Arrays.toString(arr));
        int[] ar=new int[arr.length - 1];
        for (int i = 0; i < ar.length; i++) {
            ar[i]=arr[i]+arr[i+1];
        }
        print(ar);
    }

    public static void main(String[] args) {
        int[] arr={5,4,3,2,1};
        print(arr);
    }
}
