public class Fraction {

    private int num;
    private int den;

    public Fraction(int num,int den){
        this.num=num;
        this.den=den;
        simplify();
    }

    public void printFrac(){
        System.out.println(num + "/" + den);
    }

    public void simplify(){

        int g=gcd(num,den);
        num/=g;
        den/=g;
    }

    Fraction(){};

    private static int gcd(int a,int b){
//        if(b == 0) return a;
//        return gcd(b,a % b);
        int min=Math.min(a,b);
        int max=Math.max(a,b);
        while(min != 0){
            int n=min;
            min=max%min;
            max=n;
        }
        return max;
    }

    public static Fraction add(Fraction f1,Fraction f2){
        int l=lcm(f1.den,f2.den);
        int num=f1.num*(l/f1.den) + f2.num*(l/f2.den);
        return new Fraction(num, l);
    }

    private static int lcm(int a,int b){
        int ans=1;
        while(a != 1 || b != 1){
            int n;
            if(a != 1 && b != 1) n=Math.min(a,b);
            else n=Math.max(a,b);
            if(a % n == 0) a/=n;
            if(b % n == 0) b/=n;
            ans*=n;
        }
        return ans;
    }
}
class Main{
    public static void main(String[] args) {
        Fraction f1=new Fraction(5,3);
        f1.printFrac();
        f1.simplify();
        f1.printFrac();

        Fraction f2=new Fraction(7,3);
        f2.simplify();
        f2.printFrac();

        Fraction f3=Fraction.add(f1,f2);

        f3.printFrac();

    }
}
