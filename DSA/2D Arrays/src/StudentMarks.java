import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        int[][] students=new int[4][2];
        Scanner sc=new Scanner(System.in);
//        for(int[] roll:students){
//            for (int marks:roll){
//                marks=sc.nextInt();
//            }
//        }
        for(int roll=0; roll<students.length; roll++){
            for (int marks=0; marks<students[roll].length; marks++){
                students[roll][marks]=sc.nextInt();
            }
        }

        for(int[] roll:students){
            for(int marks:roll){
                System.out.print(marks+" ");
            }
            System.out.println();
        }
    }
}
