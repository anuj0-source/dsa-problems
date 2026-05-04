public class Static {
    static int a=10;
    static int b=20;

    static void display(){
        System.out.println(a*b);
    }
    static{
        System.out.println("hello iam in static block");
    }

    public static void main(String[] args) {
        display();
    }
}
