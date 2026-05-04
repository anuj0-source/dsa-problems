public class UseStudent {

    public static void main(String[] args) {
        Student s1 = new Student("Anuj",22,99.9);
        Student s2=new Student("Nandani",21,100);

        s1.getInfo();
        s2.getInfo();

        Student s3=new Student();
        Student s4=new Student();
        Student.numOfSt();
    }
}
