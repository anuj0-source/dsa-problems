import java.util.*;

public class MapPractice {
    public static void main(String[] args) {
        Map<Integer,String> stud=new HashMap<>();

        stud.put(1,"Jack");
        stud.put(2,"Jhon");


//        stud.remove(1);

        for(int k : stud.keySet()){
            System.out.println(k + "-" + stud.get(k));
        }


        // print only values
        for(String s : stud.values()){
            System.out.println(s);
        }

        Set<Integer> ts=new TreeSet<>();

        ts.add(2);
        ts.add(3);
        ts.add(4);
        ts.add(2);
        ts.add(1);

        Object[] arr=ts.toArray();
        int[] ar=new int[arr.length];
        for(int i=0; i < arr.length; i++){
            ar[i]=(int) arr[i];
        }

        for(int ele : ar) {
            System.out.print(ele + " ");
        }
        

    }

}

