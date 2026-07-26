package assignment;

public class Student {

    private int prn;
    private int rollNo;
    private String name;
    private String course;

    public Student(int prn, int rollNo, String name, String course) {
        this.prn = prn;
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
    }

    public int getPrn() {
        return prn;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void display() {
        System.out.println("PRN : " + prn);
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name : " + name);
        System.out.println("Course : " + course);
        System.out.println("------------------------");
    }
}