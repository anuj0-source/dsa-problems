interface Animals{
    void bark();
    void eat();
}

class Cat implements Animals{
    @Override
    public void bark() {
        System.out.println("Meow, Meow!");
    }

    @Override
    public void eat() {
        System.out.println("Milk");
    }
}

class Dog implements Animals{
    @Override
    public void bark() {
        System.out.println("Bhaw, Bhaw!");
    }

    @Override
    public void eat() {
        System.out.println("Rice and curd");
    }
}
public class Practice {
    public static void main(String[] args) {
        Animals rosy=new Dog();

        Animals pussy=new Cat();

        rosy.eat();
        pussy.eat();

    }
}
