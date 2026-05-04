import java.util.Stack;

public class ReverseQueue {
    public static void main(String[] args) {
        LLQueue q=new LLQueue();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        q.print();
//        reverse(q);
//        q.print();
//        reverse(q,2);
        reverseRec(q);
        q.print();
    }

    public static void reverse(LLQueue q){
        Stack<Integer> st=new Stack<>();

        while (!q.isEmpty()){
            st.push(q.remove());
        }

        while (!st.isEmpty()){
            q.add(st.pop());
        }

    }

    public static void reverse(LLQueue q,int k){
        reverse(q);

        int n=q.size() - k;
        Stack<Integer> st=new Stack<>();
        for (int i = 0; i < n; i++) {
            st.push(q.remove());
        }

        while (!st.isEmpty()) q.add(st.pop());
    }

    public static void reverseRec(LLQueue q){
        if(q.isEmpty()) return;
        int ele=q.remove();
        reverseRec(q);
        q.add(ele);
    }
}
