import java.util.Stack;

class Practice{
    public static void main(String[] args) {
        Stack<Integer> st1=new Stack<>();
        Stack<Integer> st2=new Stack<>();

        st1.push(1);
        st1.push(2);
        st1.push(3);
        st1.push(4);
        st1.push(6);
//        copy(st1,st2);
//        System.out.println(st2);
        insertAtBottom(st1,0);
//        System.out.println(st1);
        insertAt(st1,5,5);
//        System.out.println(st1);
        reverseRec(st1);
        print(st1);
        System.out.println();
//        printRev(st1);
    }

    private static void insertAtBottom(Stack<Integer> st1, int ele) {
        if(st1.isEmpty()){
            st1.push(ele);
            return;
        }
        int n=st1.pop();
        insertAtBottom(st1,ele);
        st1.push(n);
    }

    public static void copy(Stack<Integer> st1,Stack<Integer> st2){
        if(st1.isEmpty()) return;
        int ele=st1.pop();
        copy(st1,st2);
        st2.push(ele);
    }
    public static void insertAt(Stack<Integer> st,int index,int ele){
        if(st.isEmpty()) return;
        if(st.size() == index){
            st.push(ele);
            return;
        }
        int n=st.pop();
        insertAt(st,index,ele);
        st.push(n);
    }
    public static void print(Stack<Integer> st){
        if(st.isEmpty()) return;
        int ele=st.pop();
        print(st);
        System.out.print(ele+" ");
        st.push(ele);
    }
    public static void printRev(Stack<Integer> st){
        if(st.isEmpty()) return;
        int top=st.pop();
        System.out.print(top+" ");
        printRev(st);
        st.push(top);
    }
    public static void removeBottom(Stack<Integer> st){
        if(st.isEmpty()) return;
        if(st.size() == 1){
            st.pop();
            return;
        }
        int top=st.pop();
        removeBottom(st);
        st.push(top);
    }
    public static void reverse(Stack<Integer> st){
        Stack<Integer> helper=new Stack<>();
        Stack<Integer> copy=new Stack<>();

        while (!st.isEmpty()){
            helper.push(st.pop());
        }
        while (!helper.isEmpty()){
            copy.push(helper.pop());
        }
        while (!copy.isEmpty()){
            st.push(copy.pop());
        }
    }
    public static void reverseRec(Stack<Integer> st){
        if(st.isEmpty()) return;
        int top=st.pop();
        reverseRec(st);
        insertAtBottom(st,top);
    }
}