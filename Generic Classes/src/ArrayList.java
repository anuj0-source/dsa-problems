import java.util.Iterator;

public class ArrayList<T> implements Iterable<T>{
    private T[] arr;
    private int size;

    ArrayList(){
        arr = (T[]) new Object[10];
        size=0;
    }

    public void add(T val){
        if(size == arr.length){
            T[] arr2=(T[]) new Object[arr.length*2];
            copy(arr,arr2);
            arr=arr2;
        }
        arr[size]=val;
        size++;
    }

    public int size(){
        return size;
    }

    public void remove(){
        if(size() > 0) size--;
    }

    public Iterator<T> iterator() {
        return new Iterator<T>() {
            int index = 0;

            @Override
            public boolean hasNext() {
                return index < size;
            }

            @Override
            public T next() {
                return arr[index++];
            }
        };
    }



    private void copy(T[] arr1,T[] arr2){
        for(int i=0; i < arr1.length; i++){
            arr2[i]=arr1[i];
        }
    }
}

class Main{
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<>();
        ArrayList<String> st=new ArrayList<>();
        al.add(1);
        al.add(2);
        al.add(3);
        al.add(4);

        for(int ele:al){
            System.out.print(ele+" ");
        }
        System.out.println();

        st.add("Hello");
        st.add("World!");

        for (String s:st){
            System.out.print(s+" ");
        }
    }
}