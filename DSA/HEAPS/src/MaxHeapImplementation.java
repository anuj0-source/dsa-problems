import java.util.Arrays;

class MaxHeap{
    private int[] arr;
    private int size;

    MaxHeap(){
        arr=new int[100];
        size=0;
    }

    public void add(int ele){
        if(size() == arr.length){
            arr= Arrays.copyOf(arr,arr.length * 2);
        }

        arr[size]=ele;
        size++;

        upHeapify(size - 1, (size - 2) / 2);

    }

    private void upHeapify(int child,int parent) {
        if(child == 0 || arr[child] <= arr[parent]) return;

        swap(child,parent,arr);

        int newParent=(parent - 1) / 2;

        upHeapify(parent,newParent);

    }

    public int poll(){
        if(size() == 0) throw new RuntimeException("Heap is empty!");

        swap(size - 1,0,arr);

        int top=arr[size - 1];
        arr[size - 1]=0;
        size--;

        downHeapify(0);
        return top;
    }

    private void downHeapify(int top){
        int left=top * 2 + 1;
        int right=top * 2 + 2;

        if(left >= size() && right >= size()) return;

        if(arr[top] >= arr[left] && (right >= size() || arr[top] >= arr[right])) return;

        if(right >= size() || arr[left] > arr[right] && arr[top] < arr[left] ){
            swap(top,left,arr);
            downHeapify(left);
        }

        else {
            swap(top,right,arr);
            downHeapify(right);
        }
    }

    public int size(){
        return size;
    }

    public void print(){
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public boolean isEmpty(){
        return size() == 0;
    }

    private static void swap(int i,int j,int[] arr){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }


}
public class MaxHeapImplementation {
    public static void main(String[] args) {
        MaxHeap m1=new MaxHeap();

        m1.add(1);
        m1.add(0);
        m1.add(5);
        m1.add(8);
        m1.add(15);
        m1.add(20);

        System.out.println(m1.poll());
        
        m1.print();

        System.out.println(m1.size());
    }
}
