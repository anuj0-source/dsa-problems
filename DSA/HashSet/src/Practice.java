import java.util.HashSet;
import java.util.Set;

public class Practice {
    public static void main(String[] args) {
        Set<Integer> s=new HashSet<>();
        s.add(1);
        s.add(1);
        s.add(2);
        s.add(3);
        s.add(4);

        Object[] set=s.toArray();
//        System.out.println(s.size());
        System.out.println(s);

        for(int ele:s){
            System.out.print(ele+" ");
        }

        Set<String> st=new HashSet<>();

        st.add("Anuj");
        st.add("Kumar");
        st.add("Singh");

        System.out.println(st);
    }
}
