public class LargestEle {
    public static void main(String[] args) {
        int[][] arr={
                {1,2,32,42},
                {34,24,50,52},
                {65,90,45,36},
                {23,44,52,41}
        };
        int max=largest(arr);
        System.out.println("Max element :"+max);
        System.out.println("Sum :"+sum(arr));
    }

    private static int largest(int[][] arr) {
        int max= Integer.MIN_VALUE;
        for(int i=0; i< arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                if(arr[i][j]>max){
                    max=arr[i][j];
                }
            }
        }
        return max;
    }
    static int sum(int[][] arr){
        int sum=0;
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
               sum+=arr[i][j];
            }
        }
        return sum;
    }
}
