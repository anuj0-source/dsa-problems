public class DeQueueLL {
    private DoublyNode front;
    private DoublyNode rear;
    private int size;

    DeQueueLL(){
        size=0;
    }

    public int size(){
        return size;
    }

    public void addFront(int val){
        DoublyNode n=new DoublyNode(val);

        if(size() == 0){
            front=rear=n;
        }else{
            front.prev=n;
            n.next=front;
            front=n;
        }
        size++;
    }

    public void addRear(int val){
        DoublyNode n=new DoublyNode(val);

        if(size() == 0){
            front=rear=n;
        }
        else{
            rear.next=n;
            n.prev=rear;
            rear=n;
        }
        size++;
    }

    public int removeFront(){
        if(size() == 0) throw new Error("Queue Underflow!");
        else{
            int ele=front.data;
            front=front.next;
            front.prev=null;
            size--;
            if(size() == 0) front=rear=null;
            return ele;
        }
    }

    public int removeRear(){
        if(size() == 0) throw new Error("Queue Underflow!");
        else{
            int ele=rear.data;
            rear=rear.prev;
            rear.next=null;
            size--;
            if(size() == 0) front=rear=null;
            return ele;
        }
    }

    public int getFront(){
        if(size() == 0) throw new Error("Queue is empty!");
        else return front.data;
    }

    public int gerRear(){
        if(size() == 0) throw new Error("Queue is empty!");
        else return rear.data;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public void print(){
        DoublyNode temp=front;

        while (temp != null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}
