public class CircularQueue {
    private int[] arr;
    private int front;
    private int rear;
    private int size;
    private final int n;

    CircularQueue(int capacity){
        arr=new int[capacity];
        front=-1;
        rear=-1;
        size=0;
        n=capacity;
    }

    public void add(int val){

        if(size() == 0){
            front++;
        }
        else if((rear + 1) % arr.length == front){
            System.out.println("Queue Overflow!");
            return;
        }

        rear=(rear+1) % arr.length;
        arr[rear]=val;
        size++;
    }

    public int remove(){
        if(size() == 0){
            throw new Error("Queue Underflow!");
        }else{
            int ele=arr[front];
            front=(front + 1) % n;
            size--;
            if(size() == 0) front=rear=-1;
            return ele;
        }
    }

    public int peek(){
        if(size() == 0){
            throw new Error("Queue is empty!");
        }else{
            return arr[front];
        }
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public int size(){
        return size;
    }

    public void print(){
        if(size() == 0){
            System.out.println("Queue is empty!");
            return;
        }

        int i=0;
        int j=front;
        while (i < size()){
            System.out.print(arr[j % arr.length]+" ");
            j++;
            i++;
        }
        System.out.println();
    }
}
