import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
//        int[][] arr= {
//                {1, 2, 3, 4},
//                {5, 6, 7, 8},
//                {9, 10, 11, 12},
//                {13, 14, 15, 16}
//        };

//        for(int i=0; i< arr.length; i++){
//            for(int j=0; j<arr[i].length; j++){
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//        for(int[] row:arr){
//            for(int col:row){
//                System.out.print(col+" ");
//            }
//            System.out.println();
//        }
        int[][] arr=new int[4][4];
        Scanner sc=new Scanner(System.in);
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }

        for(int[] row:arr){
            for(int col:row){
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }
}
