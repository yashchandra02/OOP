import java.util.*;
class Student {
    String usn;
    String name;
    Student(String usn, String name) {
        this.usn = usn;
        this.name = name;
    }
    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
    }
}
public class l1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter USN: ");
        String usn = sc.nextLine();
        System.out.println("Enter name: ");
        String name = sc.nextLine();
        Student s = new Student(usn, name);
        System.out.println("--- Student Details ---");
        s.display();
        System.out.println();
        System.out.println("Submitted by: Yash Chandra");
        System.out.println("USN: 1BM25CS318");
    }
}