public class TransposeOfMatrix {
    public static void main(String[] args) {
        int[][] matrix={
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };
        int[][] transpose=new int[4][4];
        trans(matrix,transpose);
        transSquare(matrix);
        for(int[] ele:matrix){
            for(int n:ele){
                System.out.print(n+" ");
            }
            System.out.println();
        }
    }
    private static void swap(int[][] arr,int i,int j){
        int temp=arr[i][j];
        arr[i][j]=arr[j][i];
        arr[j][i]=temp;
    }
    private static void transSquare(int[][] matrix) {

        for(int i=0; i< matrix.length; i++){
            for(int j=0; j<i+1; j++){
                swap(matrix,i,j);
            }
        }
    }

    private static void trans(int[][] matrix, int[][] transpose) {
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[i].length; j++){
                transpose[j][i]=matrix[i][j];
            }
        }
    }
}
