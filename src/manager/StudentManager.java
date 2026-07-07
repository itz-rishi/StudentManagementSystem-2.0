package manager;

import model.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class StudentManager {

    private ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    // Add Student
    public boolean addStudent(Student student) {

        if (searchStudent(student.getId()) != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    // Display Students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo students available.");
            return;
        }

        System.out.println("\n================ STUDENT LIST ================\n");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Search by ID
    public Student searchStudent(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    // Search by Name
    public Student searchByName(String name) {

        for (Student student : students) {

            if (student.getName().equalsIgnoreCase(name)) {
                return student;
            }
        }

        return null;
    }

    // Update Student
    public boolean updateStudent(int id,
                                 String newName,
                                 int newAge,
                                 String newCourse) {

        Student student = searchStudent(id);

        if (student == null)
            return false;

        student.setName(newName);
        student.setAge(newAge);
        student.setCourse(newCourse);

        return true;
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student == null)
            return false;

        students.remove(student);

        return true;
    }

    // Total Students
    public int getTotalStudents() {
        return students.size();
    }

    // Sort by ID
    public void sortById() {

        Collections.sort(students,
                Comparator.comparingInt(Student::getId));
    }

    // Sort by Name
    public void sortByName() {

        Collections.sort(students,
                Comparator.comparing(Student::getName));
    }

    // Getter
    public ArrayList<Student> getStudents() {
        return students;
    }

    // Setter
    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }
}