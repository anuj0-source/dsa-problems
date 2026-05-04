public class demo {
    public static void main(String[] args) {
        StringBuilder str=new StringBuilder("Hello");
        str.setCharAt(0,'M');
        str.append(" World!");
        str.append(10);
        str.insert(6,"In java ");
        str.delete(str.length()-2,str.length());
        str.reverse();


    }
}