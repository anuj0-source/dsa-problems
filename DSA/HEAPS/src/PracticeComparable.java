import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PracticeComparable {

    public static void main(String[] args) {
        Student s1=new Student("Anuj",22,8.35,3);
        Student s2=new Student("John",21,7.35,2);
        Student s3=new Student("Jack",20,9.01,4);
        Student s4=new Student("Joe",24,6.5,2);

        Student.showAll();
    }
}

class Student implements Comparable<Student>{
    private static List<Student> li=new ArrayList<>();
    private String name;
    private int roll;
    private double cgpa;
    private int year;

    Student(String name,int roll,double cgpa,int year){
        this.name=name;
        this.roll=roll;
        this.cgpa=cgpa;
        this.year=year;
        li.add(this);
    }

    public int getRoll(){
        return this.roll;
    }

    public int getYear(){
        return this.year;
    }

    public static void showAll(){
        Collections.sort(li,new RollNoComparator());
//        li.sort(new RollNoComparator());
        li.sort(new YearComparator());
        for (Student s : li){
            System.out.println("Name:"+s.name+" "+"Roll No:"+s.roll+" "+ "CGPA:"+s.cgpa+" "+"Year:"+s.year);
        }
    }

    public int compareTo(Student s){
        return Double.compare(s.cgpa,this.cgpa);
    }
}

class RollNoComparator implements Comparator<Student>{
    public int compare(Student o1,Student o2){
        return o2.getRoll() - o1.getRoll();
    }
}

class YearComparator implements Comparator<Student>{
    public int compare(Student o1,Student o2) {
        return o1.getYear() - o2.getYear();
    }
}
