public class ImplementationUsingArray {
    public static void main(String[] args) throws Exception {
        stack st1=new stack();
        st1.push(1);
        st1.push(2);
//        System.out.println(st1.isEmpty());
        System.out.println("Size: "+st1.size());
        System.out.println(st1.pop());
        st1.print();
        System.out.println("Size: "+st1.size());
        st1.print();
    }
}
