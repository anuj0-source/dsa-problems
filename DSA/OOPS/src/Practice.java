public class Practice {
    public static int add(int a,int b){
        System.out.println("fun 1");
        return a+b;
    }

    public static double add(double a,double b){
        System.out.println("fun 2");
        return a+b;
    }

    public static double add(int a,double b){
        System.out.println("fun 3");
        return a+b;
    }

    public static double add(double a,int b){
        System.out.println("fun 4");
        return a+b;
    }

    public static void show(int d){
        System.out.println((char) d);
    }
//    public void show(String s){
//        System.out.println(s);
//    }

    public static void show(char c){}

    static int n=5;

    public static int fact(int n){
        if(n <= 1) return 1;
        return n * fact(n - 1);
    }
    public static void main(String[] args) {
        add(2,2.5);
        add(2.0,2);

        show(2);

        System.out.println(fact(n));
    }
}
