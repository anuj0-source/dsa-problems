public class TwoDMul {
    public static void main(String[] args) {
        int[][] matrix={
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };

        int[][] matrix2={
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };

        int[][] res=multiply(matrix,matrix2);

        for(int[] row:res){
            for (int ele:row){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }

    private static int[][] multiply(int[][] matrix, int[][] matrix2) {
        int m=matrix.length;
        int n=matrix[0].length;

        int p=matrix2.length;
        int q=matrix2[0].length;

        int[][] res=new int[m][q];

        if(n==p){
            int resV=0;
            for(int i=0; i<m; i++){
                for(int j=0; j<q; j++){
                    int l=0;
                    while (l<n){
                        resV+=matrix[i][l]*matrix2[l][j];
                        l++;
                    }
                    res[i][j]=resV;
                    resV=0;
                }
            }
        }
        return res;
    }
}
