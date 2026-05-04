public class ArrayQueue {
    private int[] arr;

    private int size;
    private int front;
    private int rear;

    public ArrayQueue(){
        arr=new int[10];
        size=0;
        front=-1;
        rear=-1;
    }

    public void add(int val){
        if(rear + 1 == arr.length){
            int[] arr2=new int[arr.length * 2];
            copy(arr,arr2);
            arr=arr2;
        }
        if(front == -1 ) front++;
        arr[++rear]=val;
        size++;
    }

    public int remove(){
        if(front == -1){
            throw new Error("Queue Underflow!");
        }else{
            size--;
            if(size == 0) front=rear=-1;
            return arr[front++];
        }
    }

    public int peek(){
        if(front == -1){
            throw new Error("Queue is empty!");
        }else{
            return arr[front];
        }
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public void print(){
        if (size() == 0){
            System.out.println("Queue is empty!");
        }else {
            System.out.print("[");
            for (int i = front; i <= rear; i++) {
                if (i != rear) System.out.print(arr[i] + " ");
                else System.out.println(arr[i] + "]");
            }
        }
    }

    private static void copy(int[] arr,int[] copyArr){
        for(int i=0; i < arr.length; i++){
            copyArr[i]=arr[i];
        }
    }
}
