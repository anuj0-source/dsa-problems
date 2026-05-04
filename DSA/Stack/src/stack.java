public class stack {
    int[] arr;
    private int size;
    stack(){
        arr=new int[20];
        size=0;
    }
    public void push(int ele){
        if(size == arr.length){
            int[] arr2=new int[arr.length*2];
            copy(arr,arr2);
            arr=arr2;
        }
        arr[size++]=ele;
    }
    private static void copy(int[] arr,int[] copy){
        for(int i=0; i<arr.length; i++){
            copy[i]=arr[i];
        }
    }
    public int size(){
        return size;
    }
    public int peek(){
        if(size() == 0) return -1;
        return arr[size()-1];
    }
    public boolean isEmpty(){
        return size() == 0;
    }
    public int pop() throws Error, Exception {
        if(size == 0) {
            throw new Exception("Stack Underflow");
        }
        int top= arr[size-1];
        arr[size - 1]=0;
        size--;
        return top;
    }
    public void print(){
        for(int i=0; i<size(); i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}