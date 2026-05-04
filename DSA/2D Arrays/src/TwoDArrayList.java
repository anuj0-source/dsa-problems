import java.util.ArrayList;
import java.util.List;
public class TwoDArrayList {
    public static void main(String[] args) {
        List<List<Integer>> list=new ArrayList<>();

        for(int i=0; i<10; i++){
            list.add(new ArrayList<>());
        }

        list.get(0).add(0,1);
        list.get(0).add(1,2);
//        System.out.println(list.get(0));
        list.get(1).add(1);
        list.get(1).add(2);
        list.get(1).add(3);
        list.get(1).add(4);
        for(int i=0; i< list.size(); i++){
            for(int j=0; j<list.get(i).size(); j++){
                System.out.print(list.get(i).get(j)+" ");
            }
            System.out.println();
        }
    }
}
