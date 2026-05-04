public class UseQueue {
    public static void main(String[] args) {
//        ArrayQueue q=new ArrayQueue();
//        LLQueue q=new LLQueue();
//        CircularQueue q=new CircularQueue(4);
//        DeQueue q=new DeQueue();
        DeQueueLL q=new DeQueueLL();
//        q.add(1);
//        q.add(2);
//        q.add(3);
//        q.add(4);
//        q.remove();
//        q.remove();
//        q.add(5);
//        q.add(6);
//        q.print();
//        q.print();
//        while (!q.isEmpty()) q.remove();
//
//        q.add(1);
//        q.add(2);
//        q.print();
//        q.print();
//        for(int i=0; i <= 100000000; i++){
//            q.add(i);
//        }

//        q.print();
//        q.remove();
//        System.out.println(q.peek());

        for(int i=0; i <= 1000000; i++) {
            q.addRear(1);
            q.addRear(2);
            q.addRear(3);
            q.addRear(4);
            q.addFront(0);

        }
        q.print();
    }
}
