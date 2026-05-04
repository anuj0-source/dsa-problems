public class Student {
    private String name;
    private int rollNo;
    private double percentage;

    private static int numOfStu=0;

    public Student(String name,int rollNo,double percentage){
        this.name=name;
        this.rollNo=rollNo;
        this.percentage=percentage;
        numOfStu++;
    }

    public Student(){
        numOfStu++;

    }
    public void getInfo() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Percentage: " + percentage);
    }

    public static void numOfSt(){
        System.out.println(numOfStu);
    }

//    public void setRollNo(int rollNo){
//        this.rollNo=rollNo;
//    }
//
//    public void setName(String name){
//        this.name=name;
//    }
//
//    public void setPercentage(double percentage){
//        this.percentage=percentage;
//    }
}

