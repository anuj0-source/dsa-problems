import java.util.Arrays;

class MinHeap{
    private int[] arr=new int[100];

    private int size;

    MinHeap(){
        size=0;
    }

    public void add(int ele){
        if(size() == arr.length){
            arr= Arrays.copyOf(arr,arr.length * 2);
        }

        arr[size++]=ele;
        upHeapify();
    }

    public int size(){
        return size;
    }

    private void upHeapify(){
        int child = size - 1;
        int parent=(child - 1) / 2;

        while (child != 0 && arr[child] < arr[parent]) {
            swap(child, parent, arr);
            child = parent;
            parent=(child - 1) / 2;
        }
    }

    public void downHeapify(){
        int top=0;

        while((top * 2 + 1) < size() && (arr[top] > arr[top * 2 + 1]) || (top *2 + 2 < size() &&arr[top] > arr[top * 2 + 2])){
            int left=top * 2 + 1;
            int right=top * 2 + 2;

            int lchild=arr[left];
            int rchild=Integer.MAX_VALUE;
            if(right < size()) rchild=arr[right];
            if(right >= size() || (lchild == rchild && arr[top] > lchild) || lchild < rchild){
                swap(left,top,arr);
                top=left;
            }

            else{
                swap(right,top,arr);
                top=right;
            }

        }
    }


    public int poll(){
        if (size() < 1){
            throw new RuntimeException("Heap is Empty!");
        }

        swap(0,size - 1,arr);
        int top=arr[size - 1];
        arr[size - 1]=0;
        size--;
        downHeapify();
        return top;
    }

    public static void swap(int i,int j,int[] arr){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public void print(){
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] +" ");
        }
        System.out.println();
    }

}
public class MinHeapImplementation {
    public static void main(String[] args) {
        MinHeap m=new MinHeap();

        m.add(10);
        m.add(2);
        m.add(5);
        m.add(20);
        m.add(15);
        m.add(1);
        m.add(50);
        m.add(0);

        m.poll();


        m.print();
        System.out.println("Size of Heap: "+m.size());
    }
}
