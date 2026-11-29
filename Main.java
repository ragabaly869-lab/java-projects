import java.util.ArrayList;

class Student {
    int id;
    String name;
    double grade;
    Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }
    void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Grade: " + grade);
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(1, "Ali", 85.5));
        students.add(new Student(2, "Sara", 92.0));
        students.add(new Student(3, "Omar", 78.0));
        System.out.println("=== Student List ===");
        for (Student s : students) {
            s.display();
        }
    }
}
