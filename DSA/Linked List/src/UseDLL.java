public class UseDLL {
    public static void main(String[] args) {
        DLinkedList l1=new DLinkedList();
        l1.insertFirst(1);
        l1.insertEnd(2);
        l1.insertEnd(1);
        l1.insertEnd(1);
        l1.insertFirst(1);
        l1.insertAt(3,4);
        l1.insertAt(4,5);

        l1.print();
//        l1.printRev();
        System.out.println(l1.isPalindrome());

        DLinkedList l2=new DLinkedList();
        l2.insertEnd(1);
        l2.insertEnd(2);
        l2.insertEnd(1);

        l2.print();
        System.out.println(l2.isPalindrome());
    }
}
