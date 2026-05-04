public class DLinkedList {
    DoublyNode head;
    DoublyNode tail;

    private int size=0;

    public void print(){
        DoublyNode temp=head;
        while(temp != null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public void insertFirst(int data){
        DoublyNode node=new DoublyNode(data);
        if(head == null){
            head=node;
            tail=node;
        }else {
            node.next = head;
            head.prev=node;
            head = node;
        }
        size++;
    }

    public void insertEnd(int data){
        DoublyNode node=new DoublyNode(data);
        if(head == null){
            head=node;
        }else{
            tail.next=node;
            node.prev=tail;
        }
        tail=node;
        size++;
    }

    public int size(){
        return size;
    }

    public void printRev(){
        DoublyNode temp=tail;
        while (temp != null){
            System.out.print(temp.data +" -> ");
            temp=temp.prev;
        }
        System.out.println("null");
    }

    public void display(DoublyNode node){
        DoublyNode temp=node;
        boolean flag=false;
        while(temp != null){
            if(temp.prev==null){
                flag=true;
            }
            if(flag) {
                System.out.print(temp.data+" -> ");
                temp = temp.next;
            }
            else temp=temp.prev;
        }
        System.out.println("null");
    }

    public DoublyNode get(int indx){
        DoublyNode temp=head;
        for(int i=0; i<indx; i++){
            temp=temp.next;
        }
        return temp;
    }

    public boolean isPalindrome(){
        if(size() == 0)return false;
        if (size() == 1) return true;
        DoublyNode t1=head;
        DoublyNode t2=head;

        while(t2 != null && t2.next != null){
            t1=t1.next;
            t2=t2.next.next;
        }
        if (t2 == null) {
            t2 = t1;
            t1=t1.prev;
        }else {
            t2=t1;
        }
        while (t1 != null && t2 != null){
            if(t1.data != t2.data) return false;
            else {
                t1=t1.prev;
                t2=t2.next;
            }
        }

        return true;
    }

    public void insertAt(int index,int data) {
        if (index < 0 || index > size) {
            System.out.println("Invalid index!");
            return;
        }
        if (index == 0) insertFirst(data);
        else if (index == size) insertEnd(data);
        else {

            DoublyNode node = new DoublyNode(data);
            DoublyNode temp = head;
            for (int i = 1; i < index; i++) {
                temp = temp.next;
            }

            node.next = temp.next;
            temp.next = node;
            node.prev = node.next.prev;
            node.next.prev = node;
            size++;
        }
    }

    public void removeFirst(){
        if(size == 0) return;
        if(size == 1){
            head= head.next;
        }
        else{
            head.next.prev=null;
            DoublyNode temp=head.next;
            head.next=null;
            head=temp;
        }
        size--;
    }

    public void removeLast(){
        if(size == 0) return;
        if(size == 1){
            head=tail=null;
        }
        else {
            tail=tail.prev;
            tail.next.prev=null;
            tail.next=null;
        }
        size--;
    }

    public void removeAt(int index){
        if(index < 0 || index >= size) return;
        if(index == 0) removeFirst();
        else if (index == size-1) removeLast();
        else {
            DoublyNode temp=head;
            for(int i=1; i<index; i++){
                temp=temp.next;
            }
            temp.next.prev=null;
            temp.next=temp.next.next;
            temp.next.prev=temp;
        }
        size--;
    }

    public void set(int index,int data){
        if(index < 0 || index == size) return;
        DoublyNode temp=head;
        for(int i=0; i<index; i++){
            temp=temp.next;
        }
        temp.data=data;
    }

}
