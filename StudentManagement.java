import java.util.ArrayList;

public class StudentManagement {

    ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully!\n");
    }

    // View All Students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.\n");
            return;
        }

        for (Student s : students) {
            s.displayStudent();
        }
    }

    // Search Student by ID
    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student Found:\n");
                s.displayStudent();
                return;
            }
        }

        System.out.println("Student not found.\n");
    }

    // Delete Student
    public void deleteStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                System.out.println("Student Deleted Successfully!\n");
                return;
            }
        }

        System.out.println("Student not found.\n");
    }
}