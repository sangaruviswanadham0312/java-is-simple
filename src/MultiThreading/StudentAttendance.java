package MultiThreading;

class Student extends Thread {
    String name;
    double attendance;
    Student(String name, double attendance) {
        this.name = name;
        this.attendance = attendance;
    }
    public void run() {
        System.out.println("Student Name: " + name);
        System.out.println("Attendance: " + attendance + "%");
        System.out.println("----------------------");
    }
}
public class StudentAttendance {
    public static void main(String[] args) {
        Student s1 = new Student("Vishwa", 85.5);
        Student s2 = new Student("Yamini", 90.0);
        Student s3 = new Student("Kalpana", 78.5);
        s1.start();
        s2.start();
        s3.start();
    }
}