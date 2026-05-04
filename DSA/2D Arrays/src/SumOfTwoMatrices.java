public class SumOfTwoMatrices {
    public static void main(String[] args) {
        int[][] arr1={
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };
        int[][] arr2={
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };

        int [][] result=new int[4][4];
        sum(arr1,arr2,result);
        for(int[] row:result){
            for(int ele:row){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
    static void sum(int[][] arr1,int[][] arr2,int[][] result){
        for(int i=0; i<arr1.length; i++){
            for(int j=0; j<arr1[i].length; j++){
                result[i][j]=arr1[i][j]+arr2[i][j];
            }
        }
    }
}
