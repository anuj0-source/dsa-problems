import java.util.Arrays;
import java.util.ArrayList;
public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<>();
//        int[] arr={2,1,54,3,645,4,32,64,754,75};
//        Arrays.sort(arr);
//        for(int ele:arr){
//            System.out.print(ele+" ");
//        }
        for (int i = 0; i < 10; i++) {
            al.add(i);
        }
        al.add(10,10);
        al.add(2,11);
        al.add(0,-1);
        al.remove(1);

        System.out.println(al);
        System.out.println(al.size());
    }
}
