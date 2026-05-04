public class DeQueue {
    private int[] arr;
    private int front;
    private int rear;
    private int size;

    DeQueue(){
        arr=new int[10];
        front=rear=-1;
        size=0;
    }

    public int size(){
        return size;
    }

    public void addFront(int val){
        if(size() == 0) {
            addRear(val);
            return;
        }
        if(front > 0){
            front--;
        }
        else{
            if(size() == arr.length) increaseCapacity();
            for (int i = rear; i >= front; i--) {
                arr[i+1]=arr[i];
            }
            rear++;
        }
        arr[front]=val;
        size++;
    }

    public void addRear(int val){
        if(size() == arr.length) increaseCapacity();

        if(front == -1) front++;
        arr[++rear]=val;
        size++;
    }

    public int removeFront(){
        if(size() == 0){
            throw new Error("Queue underflow!");
        }else{
            int ele=arr[front++];
            size--;
            if(size() == 0) front=rear=-1;
            return ele;
        }
    }

    public int removeRear(){
        if(size() == 0){
            throw new Error("Queue underflow!");
        }else{
            int ele=arr[rear--];
            size--;
            if(size() == 0) front=rear=-1;
            return ele;
        }
    }

    public int getFront(){
        if(size() == 0) throw new Error("Queue is empty!");
        else return arr[front];
    }

    public int getRear(){
        if(size() == 0) throw new Error("Queue is empty!");
        else return arr[rear];
    }

    public void print(){
        for (int i = front; i <= rear ; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    private void increaseCapacity(){
        int[] arr1=new int[arr.length * 2];

        for(int i=0; i < arr.length; i++){
            arr1[i]=arr[i];
        }

        arr=arr1;
    }
}
