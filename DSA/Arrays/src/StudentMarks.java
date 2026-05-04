public class StudentMarks {
    static void marks(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 35) {
                System.out.println(i);
            }
        }
    }
    static int sum(int[] arr){
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] arr = {40, 30, 55, 60, 20, 25, 41, 100};
        System.out.println("Failed students:");

        marks(arr);
        System.out.println("Sum:"+sum(arr));
    }
}