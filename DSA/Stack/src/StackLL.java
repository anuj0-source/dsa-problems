public class StackLL {
    private int size;
    private Node head;
    StackLL(){
        size=0;
    }
    public void push(int ele){
        Node n=new Node(ele);
        n.next=head;
        head=n;
        size++;
    }
    public int pop(){
        if(size == 0){
            throw new Error("Stack Underflow");
        }
        int top=head.data;
        head=head.next;
        size--;
        return top;
    }
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size()==0;
    }
    public void print(){
        if(size == 0){
            System.out.println("Stack is Empty!");
            return;
        }
        Node temp=head;
        display(temp);
        System.out.println();

    }
    private static void display(Node temp){
        if(temp == null) return;
        display(temp.next);
        System.out.print(temp.data+" ");
    }
    public int peek(){
        if(size == 0) return -1;
        return head.data;
    }
}
