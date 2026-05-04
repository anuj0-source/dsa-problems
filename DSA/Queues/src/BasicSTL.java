import java.util.LinkedList;
import java.util.Queue;

class BasicSTL{
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);

//        q.poll();
//        q.remove();


        print(q);
    }
    public static void print(Queue<Integer> q){
        Queue<Integer> helper=new LinkedList<>();

        while(!q.isEmpty()) {
            System.out.print(q.peek() + " ");
            helper.add(q.poll());
        }
        System.out.println();

        while(!helper.isEmpty()){
            q.add(helper.poll());
        }

    }
}