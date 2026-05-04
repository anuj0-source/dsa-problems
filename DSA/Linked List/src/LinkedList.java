public class LinkedList {
    private LNode head;
    private LNode tail;

    private int size;

    LinkedList(){
        size=0;
    }

    public LNode getHead(){
        return head;
    }
    public LNode getTail(){
        return tail;
    }

    public void print(){
        LNode temp=head;
        while (temp != null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public void addAtEnd(int val){
        LNode a=new LNode(val);
        if(head == null) {
            head = a;
        }
        else{
            tail.next=a;
        }
        tail=a;
        size++;
    }

    public void addAtFirst(int val){
        LNode a=new LNode(val);
        if(tail == null){
            tail=a;
        }
        else{
            a.next=head;
        }
        head=a;
        size++;
    }

    public void add(int index,int val){

        if(index >= size) addAtEnd(val);
        else if(index == 0) addAtFirst(val);

        else{
            LNode a=new LNode(val);
            LNode temp=head;
            for(int i=0; i<index-1; i++){
                temp=temp.next;
            }
            a.next=temp.next;
            temp.next=a;

            size++;
        }

    }

    public int size(){
        return size;
    }

    public int get(int index){
        if(index >= size || index < 0) return -1;
        if(index == 0) return head.data;

        if (index == size - 1) return tail.data;

        LNode temp=head;

        int i=0;

        while (i != index){
            temp=temp.next;
            i++;
        }

        return temp.data;

    }

    public void set(int index,int val){
        if(index == 0){
            head.data=val;
        }
        else if(index == size-1){
            tail.data=val;
        }
        else if(index >= size) System.out.println("Invalid Index!");
        else{
            LNode temp=head;
            for(int i=1; i<=index; i++){
                temp=temp.next;
            }
            temp.data=val;
        }
    }

    public void remove(int index){

        if(index >= size || size == 0 || index < 0){
            System.out.println("invalid Index!");
            return;
        }

        if(index == 0){
            head=head.next;
            if(head == null) tail=null;
        }

        else{
            LNode t1=head;
            LNode t2=head.next;

            for(int i=1; i<index; i++){
                t1=t1.next;
                t2=t2.next;
            }

            t1.next=t2.next;
            t2.next=null;

            if(t1.next == null) tail=t1;
        }
        size--;
    }
}
