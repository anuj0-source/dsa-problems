public class RotateNinetyDeg {
    public static void main(String[] args) {
        int[][] matrix={
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };


        int[][] arr=rotate(matrix);
        for(int[] ele:arr){
            for (int n:ele){
                System.out.print(n+" ");
            }
            System.out.println();
        }
    }

    private static int[][] rotate(int[][] matrix) {
        int[][] arr=new int[matrix[0].length][matrix.length];
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[i].length; j++){
                arr[j][i]=matrix[i][j];
            }
        }
        for(int[] arr1:arr){
            int i=0;
            int j=arr1.length-1;
            while (i<j){
                int temp=arr1[i];
                arr1[i]=arr1[j];
                arr1[j]=temp;
                i++;
                j--;
            }
        }
        return arr;
    }
}
