public class LLQueue {
    private Node front;
    private Node rear;

    private int size;

    LLQueue(){
        front=null;
        rear=null;
        size=0;
    }

    public void add(int val){
        Node n=new Node(val);
        if(size() == 0){
            front=n;
        }else{
            rear.next=n;
        }
        rear=n;
        size++;
    }

    public int remove(){
        if(size() == 0){
            throw new Error("Queue underflow!");
        }else{
            Node temp=front;
            front=front.next;
            temp.next=null;
            size--;
            if(size == 0) front=rear=null;
            return temp.data;
        }
    }

    public int peek(){
        if(size() == 0){
            throw new Error("Queue is empty!");
        }else{
            return front.data;
        }
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public void print(){
        Node temp=front;
        System.out.print("[");
        while (temp != null){
            if(temp.next != null) System.out.print(temp.data+" ");
            else System.out.println(temp.data+"]");
            temp=temp.next;
        }
    }

    public int size(){
        return size;
    }

}
