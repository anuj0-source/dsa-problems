public class ArrayList {
    private int size=0;
    private int[] arr;
    ArrayList(){
        arr=new int[5];
    }

    public void add(int ele){
        ensureCapacity();
        arr[size]=ele;
        size++;
    }

    public int size(){
        return size;
    }

    public void set(int indx,int ele){
        arr[indx]=ele;
    }

    public void remove(){
        arr[size-1]=0;
        size--;
    }

    public int get(int indx) {
        if (indx >= size || indx < 0) {
            System.out.println("Array index out of bound");
            return -1; // default value
        }
        return arr[indx];
    }

    public void add(int index,int ele){
        ensureCapacity();
        shift(arr,index);
        arr[index]=ele;
        size++;
    }

    public void print(){
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }


    private void shift(int[] arr,int index) {
        for(int i=size; i>index; i--){
            arr[i]=arr[i-1];
        }
    }

    private void ensureCapacity() {
        if (arr.length == size) {
            int[] arr2 = new int[arr.length * 2];
            copy(arr, arr2);
            arr = arr2;
        }
    }

    private static void copy(int[] arr, int[] arr2) {
        for(int i=0; i < arr.length; i++){
            arr2[i]=arr[i];
        }
    }
}

class Main1{
    public static void main(String[] args) {
        ArrayList al=new ArrayList();
        al.add(1);
        al.add(2);
        al.add(3);
        al.add(4);
        al.add(5);
        al.add(0,0);

        al.add(0,-1);
        al.add(6,6);
        al.print();
        al.remove();
        al.print();

        ArrayList al1=new ArrayList();
        al1.add(1);
        al1.add(2);
        al1.add(3);
        al1.add(4);
        al1.add(0,0);
        al1.print();

        System.out.println(al.get(9));
        System.out.println(al1.size());
    }
}
