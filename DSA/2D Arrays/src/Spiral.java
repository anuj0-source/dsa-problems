
public class Spiral {
    public static void main(String[] args) {
//        int[][] matrix={
//                {1,2,3,4,5},
//                {6,7,8,9,10},
//                {11,12,13,14,15},
//                {16,17,18,19,20},
//                {21,22,23,24,25}
//        };
        int[][] matrix={
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
        };

        printSpiral(matrix);
    }

    private static void printSpiral(int[][] matrix) {
        int minRow=0;
        int maxRow=matrix.length-1;
        int minCol=0;
        int maxCol=matrix[0].length-1;


        while(minRow<=maxRow && minCol<=maxCol){

            for(int k=minCol; k<=maxCol; k++){
                System.out.print(matrix[minRow][k]+" ");
            }
            minRow++;

            for(int k=minRow; k<=maxRow; k++){
                System.out.print(matrix[k][maxCol]+" ");
            }
            maxCol--;

            if(maxRow >= minRow) {
                for (int k = maxCol; k >= minCol; k--) {
                    System.out.print(matrix[maxRow][k] + " ");
                }
                maxRow--;
            }

            if(maxCol >= minCol) {
                for (int k = maxRow; k >= minRow; k--) {
                    System.out.print(matrix[k][minCol] + " ");
                }
                minCol++;
            }

        }
    }
}
