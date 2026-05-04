public class PrintWaveForm {
    public static void main(String[] args) {
        int[][] matrix={
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };
        printWave(matrix);
    }

    private static void printWave(int[][] matrix) {

        for(int i=0; i<matrix.length; i++){
            if(i%2!=0){
                int j=matrix[i].length-1;
                while (j>=0) {
                    System.out.print(matrix[i][j--] + " ");
                }
            }else{
                int j=0;
                while (j<matrix[i].length){
                    System.out.print(matrix[i][j++]+" ");
                }
            }
        }

    }
}
