package assignment;

import java.util.*;

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addStudent() {

        System.out.print("Enter PRN : ");
        int prn = sc.nextInt();

        System.out.print("Enter Roll No : ");
        int roll = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Course : ");
        String course = sc.nextLine();

        students.add(new Student(prn, roll, name, course));

        System.out.println("Student Added Successfully.");
    }

    public static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No Records Found");
            return;
        }

        for (Student s : students)
            s.display();
    }

    public static void searchStudent() {

        System.out.print("Enter PRN : ");
        int prn = sc.nextInt();

        for (Student s : students) {

            if (s.getPrn() == prn) {
                s.display();
                return;
            }
        }

        System.out.println("Student Not Found");
    }

    public static void updateStudent() {

        System.out.print("Enter PRN : ");
        int prn = sc.nextInt();

        sc.nextLine();

        for (Student s : students) {

            if (s.getPrn() == prn) {

                System.out.print("New Name : ");
                s.setName(sc.nextLine());

                System.out.print("New Course : ");
                s.setCourse(sc.nextLine());

                System.out.println("Updated Successfully");
                return;
            }
        }

        System.out.println("Student Not Found");
    }

    public static void deleteStudent() {

        System.out.print("Enter PRN : ");
        int prn = sc.nextInt();

        Iterator<Student> it = students.iterator();

        while (it.hasNext()) {

            Student s = it.next();

            if (s.getPrn() == prn) {
                it.remove();
                System.out.println("Deleted Successfully");
                return;
            }
        }

        System.out.println("Student Not Found");
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n1.Add Student");
            System.out.println("2.Display Students");
            System.out.println("3.Search Student");
            System.out.println("4.Update Student");
            System.out.println("5.Delete Student");
            System.out.println("6.Exit");

            System.out.print("Choice : ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:
                addStudent();
                break;

            case 2:
                displayStudents();
                break;

            case 3:
                searchStudent();
                break;

            case 4:
                updateStudent();
                break;

            case 5:
                deleteStudent();
                break;

            case 6:
                System.out.println("Thank You");
                break;

            default:
                System.out.println("Invalid Choice");
            }

        } while (choice != 6);

    }
}